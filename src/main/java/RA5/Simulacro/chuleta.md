# Todo sobre las consultas XQuery

## 1. La idea general

**Analogía:** una consulta XQuery es una **cadena de montaje en una fábrica**.
- `for` coge las piezas una a una de la caja.
- `where` descarta las defectuosas.
- `order by` las coloca en orden.
- `return` las empaqueta en el formato final.

```
XML ──► for ──► let ──► where ──► order by ──► return ──► resultado
        │        │        │          │            │
   1 tupla por  guarda   filtra    ordena     construye la
   cada nodo    cálculos tuplas    tuplas     salida
```

Es el mismo esquema que SQL:

| XQuery | SQL | Para qué |
|---|---|---|
| `for $h in //hospital` | `FROM hospital h` | recorrer filas |
| `let $n := count(...)` | variable/subconsulta | guardar un cálculo |
| `where ...` | `WHERE` | filtrar |
| `order by ...` | `ORDER BY` | ordenar |
| `return ...` | `SELECT` | qué devuelvo |

Datos que usaré (los de tus XML):
```
H1 La Paz        Madrid     2 tel      H4 San Carlos   Sevilla  2 tel
H2 Fund. Jiménez Madrid     2 tel      H5 V. del Rocío Sevilla  3 tel
H3 Quirón        Barcelona  2 tel
```

## 2. Las variables (`$h`, `$m`, `$n`...)

**Analogía:** una variable es una **etiqueta adhesiva** que pegas a lo que sacas de la caja para poder referirte a ello después.

- Empiezan siempre por `$`. El nombre lo eliges tú (`$h`, `$hospital`, `$x`).
- `for` usa `in`, y `let` usa `:=`. Mezclarlos es error de sintaxis.
- Una variable solo existe dentro de su consulta. En la opción 8 del profe, `$m` y `$h` no existen fuera del FLWOR.

## 3. `for`: recorrer

`for` crea **una iteración por cada nodo**.

```xquery
for $h in /hospitales/hospital      (: $h vale H1, luego H2, ... H5 :)
return $h/nombre                    (: se ejecuta 5 veces :)
```

**Varias variables en un `for` = producto cartesiano** (todas las combinaciones):

```
for $m in medicos (5), $h in hospitales (5)   →   25 combinaciones
                                                      │
                                    [@id = $m/hospital_id] deja solo las 5 que encajan
```

Contador de posición con `at`:
```xquery
for $h at $i in /hospitales/hospital
return concat($i, ". ", $h/nombre)      (: 1. Hospital La Paz, 2. ... :)
```

## 4. `let`: guardar un resultado completo

```xquery
let $h := /hospitales/hospital          (: $h contiene LOS 5 hospitales a la vez :)
return count($h)                        (: 5, se ejecuta UNA vez :)
```

**Diferencia clave:**
```
for $x in //telefono   →  $x = un teléfono, return se ejecuta 9 veces
let $x := //telefono   →  $x = los 9 teléfonos juntos, return se ejecuta 1 vez
```

**Truco para el examen:** si vas a aplicar `count`, `max`, `sum`, `avg`, necesitas una **secuencia entera**, es decir, `let`.

`for` + `let` combinados (muy habitual), el hospital con su número de teléfonos:
```xquery
for $h in /hospitales/hospital
let $n := count($h/telefonos/telefono)     (: $n se recalcula para CADA hospital :)
return <hospital nombre="{$h/nombre}" telefonos="{$n}"/>
```
Dentro de un atributo, las llaves `{ }` también evalúan la expresión.

## 5. `where`: filtrar

```xquery
for $h in /hospitales/hospital
where $h/ciudad = 'Madrid'                       (: una condición :)
  and count($h/telefonos/telefono) > 1           (: varias con and / or :)
return $h/nombre
```

**`where` o predicado `[ ]`: dan el mismo resultado:**
```xquery
//hospital[ciudad='Madrid']                             (: predicado :)
for $h in //hospital where $h/ciudad='Madrid' return $h (: where :)
```
El predicado es más corto, y `where` es más legible cuando hay varias variables.

**Operadores:** `=`, `!=`, `<`, `>`, `<=`, `>=`, `and`, `or`, `not(...)`.
(En XQuery se escribe `=` con **un solo igual**; `==` no existe.)

## 6. `order by`: ordenar

```xquery
for $h in //hospital
order by $h/nombre ascending          (: por defecto es ascending; "descending" invierte :)
return $h/nombre
```
Se pueden poner varios criterios: `order by $h/ciudad, $h/nombre`.

**Trampa con números:** si ordenas por un precio, XQuery puede ordenarlo como **texto** (`"100" < "20"`). Fuerza el número:
```xquery
order by number($p/precio) descending
```

## 7. `return`: construir la salida

Tres formas de devolver varios campos:

```xquery
(: 1. Elemento nuevo. Lo más usado :)
return <medico>{$m/nombre}{$m/especialidad}</medico>

(: 2. Texto plano :)
return concat($m/nombre, ' - ', $h/nombre)

(: 3. Secuencia entre paréntesis :)
return ($m/nombre, $m/especialidad)
```

**Las llaves `{ }`** significan "aquí dentro evalúa la expresión". Sin ellas, sale el texto literal `$m/nombre`.

| Escribo | Sale |
|---|---|
| `{$h/nombre}` | `<nombre>Hospital La Paz</nombre>` |
| `{$h/nombre/text()}` | `Hospital La Paz` |
| `{string($h/nombre)}` | `Hospital La Paz` |
| `{data($h/nombre)}` | `Hospital La Paz` |

## 8. Funciones de agregación (las que más caen)

**Analogía:** el cajero del supermercado, que coge **todas las cosas del carro** y te devuelve **un solo número**: cuántas, el total, la media...

| Función | Devuelve |
|---|---|
| `count(secuencia)` | cuántos elementos hay |
| `sum(secuencia)` | suma |
| `avg(secuencia)` | media |
| `max(secuencia)` / `min(secuencia)` | mayor / menor |

Hay que pasarles **la secuencia entera**, nunca un nodo suelto dentro de un `for`.

**Ejemplos con tus datos:**
```xquery
count(/hospitales/hospital)                      (: 5 :)
count(//hospital[ciudad='Madrid'])               (: 2 :)
count(//telefono)                                (: 9 :)
```

**Agregación por grupos** (como `GROUP BY`):
```xquery
for $c in distinct-values(//hospital/ciudad)     (: Madrid, Barcelona, Sevilla :)
return <ciudad nombre="{$c}">{ count(//hospital[ciudad = $c]) }</ciudad>
```
`distinct-values()` elimina repetidos.

**El patrón "el que tiene el máximo/mínimo":** es el más preguntado. Se hace en dos pasos, calcular el máximo y luego filtrar por él.
```xquery
(: Hospital con más teléfonos :)
let $max := max(for $h in //hospital return count($h/telefonos/telefono))   (: 3 :)
for $h in //hospital
where count($h/telefonos/telefono) = $max
return $h/nombre                                 (: Hospital Virgen del Rocio :)
```

**Versión corta con predicado:**
```
(: Producto más caro de todos (estructura supuesta de Productos.xml) :)
//producto[precio = max(//producto/precio)]

(: Más barato de la zona 20 :)
//producto[zona = 20][precio = min(//producto[zona = 20]/precio)]
```
El `min` se calcula sobre **el mismo subconjunto** que el filtro. Si olvidas `[zona=20]` dentro del `min`, comparas contra el mínimo global.

**Media:**
```
avg(//producto[denominacion = 'Micro']/precio)
```

*(No tengo `Productos.xml` ni `Sucursales.xml`, así que ahí los nombres de etiquetas son supuestos. Súbelos y lo hacemos con los reales.)*

## 9. Otras herramientas útiles

```xquery
(: if / then / else: el else es OBLIGATORIO :)
if (count($h/telefonos/telefono) > 2) then 'muchos' else 'pocos'

(: contains / starts-with: búsqueda parcial de texto :)
//hospital[contains(nombre, 'Hospital')]

(: some / every: cuantificadores :)
//hospital[some $t in telefonos/telefono satisfies starts-with($t, '444')]

(: Posición :)
(//hospital)[1]            (: primero de todos :)
```

## 10. Cómo se ejecuta en Java

Las funciones de agregación devuelven **un valor atómico** (un número), no un nodo. En tu `Main`, `for (XdmItem item : resultado) System.out.println(item)` lo imprime directamente (por ejemplo `5`), y `resultado.size()` será 1, nunca 0.

## 11. Errores típicos de examen

1. **`id` en lugar de `@id`.** No da error, devuelve vacío.
2. **`count`/`max` dentro de un `for` sobre un solo nodo:** `for $h in //hospital return max($h/...)` calcula el máximo de uno solo.
3. **Olvidar el `else`** en `if-then-else` (usa `else ()`).
4. **Comparar el máximo con otro subconjunto** (el ejemplo de zona 20).
5. **Ordenar números como texto** (`number()`).
6. **Coma sin contenedor en el `return`.** Envuélvelo en `<x>{...}</x>`, `concat()` o paréntesis.
7. **Dentro de un String Java, comillas simples** (`'Madrid'`) y un **espacio al final de cada línea** concatenada.
8. **`==`, `&&`, `||`:** en XQuery son `=`, `and`, `or`.

## 12. Mini-chuleta para mañana

```
Recorrer + filtrar + devolver:  for $x in RUTA  where COND  return SALIDA
Contar:                          count(RUTA)
Máx/mín de todo:                 //nodo[campo = max(//nodo/campo)]
Por grupos:                      for $g in distinct-values(...) return <g>{count(...)}</g>
Cruzar dos ficheros:             for $a in doc(..)//a, $b in doc(..)//b[@id=$a/ref]
Atributo:                        @   |   Texto: text()   |   Texto de varios: concat()
```

Juntar 3 XML y herramientas nuevas

No tengo un tercer fichero tuyo, así que invento Citas.xml (ficticio, solo para practicar). Cada cita apunta a un médico, y cada médico a un hospital:

Citas.xml                 Medicos.xml               Hospitales.xml
cita                      medico                    hospital
├─ @id                    ├─ @id  ◄──────┐          ├─ @id  ◄──────┐
├─ medico_id ─────────────┘              │          ├─ nombre      │
├─ paciente               └─ hospital_id ─┼──────────┘ └─ ciudad
└─ fecha                                  (hospital_id = @id)

Analogía: es una cadena de papeles. La cita te dice "médico 3", el médico dice "hospital H3", y el hospital te da la ciudad. Para llegar de la cita a la ciudad hay que dar dos saltos.

Join de 3 ficheros
   
xquery

```
   for $c in doc('file:Citas.xml')//cita,
   $m in doc('file:Medicos.xml')//medico[@id = $c/medico_id],
   $h in doc('file:Hospitales.xml')//hospital[@id = $m/hospital_id]
   where $h/ciudad = 'Madrid'
   return <cita>
   <paciente>{$c/paciente/text()}</paciente>
   <medico>{$m/nombre/text()}</medico>
   <hospital>{$h/nombre/text()}</hospital>
   </cita>
```
   Cada for puede usar las variables anteriores, nunca las posteriores.
   Con 3 ficheros sigue la misma regla: un predicado [... = $anterior/...] por cada salto.
   En Java sigue valiendo Operaciones.ejecutarConsulta(xquery, archivo), porque todo entra por doc().