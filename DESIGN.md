# Sistema de diseño visual — Sanidad Castilla-La Mancha (SESCAM)

> Documento de referencia visual para el proyecto **Silvia**.
> Fuente analizada: [https://sanidad.castillalamancha.es/](https://sanidad.castillalamancha.es/)
> Fecha de análisis: 2 de diciembre de 2026
> Método: inspección del HTML público y de las hojas de estilo del tema `jccm_subtema` / `omega_jccm` (Drupal 7 + Omega).
>
> Este documento describe los valores **observados en la web**, no una copia literal del manual oficial. Para usos corporativos oficiales debe contrastarse con el [Manual de identidad corporativa SESCAM](https://sanidad.castillalamancha.es/files/identidad_corporativa_sescam.pdf) y con los recursos gráficos oficiales de la Junta de Comunidades de Castilla-La Mancha.

---

## 1. Lectura de marca

La web transmite una identidad **institucional, sanitaria, sobria y funcional**:

- **Azul institucional** como color vertebrador (confianza, sanidad pública, Administración).
- **Grises claros** para separar bloques y reducir ruido visual.
- **Granate/magenta** reservado a acciones y llamadas a la atención (botones, paginación, banderolas).
- **Tipografía de sistema** (Helvetica/Arial): rápida, neutra y muy legible; sin fuentes decorativas.
- **Jerarquía clara**: cabecera con doble barra (perfiles en negro + temas en gris), menús desplegables tipo *mega menú*, carrusel de portada a ancho completo y contenido en columnas.
- **Estética de portal público**: densidad informativa alta, bordes rectos, sombras discretas y radios pequeños. La prioridad es encontrar información, no el efecto visual.

### Principios de diseño derivados

1. **Claridad antes que ornamentación.** El contenido manda; los adornos son mínimos.
2. **Azul para navegar, granate para actuar.** No mezclar ambos roles.
3. **Bloques de gris claro para agrupar.** El blanco es el fondo base; el gris comunica “contenedor secundario”.
4. **Legibilidad primero.** Texto oscuro sobre fondos claros, tamaños generosos en portada.
5. **Consistencia institucional.** Logotipos, azul y tipografía sans-serif en todos los canales.

---

## 2. Paleta de color

### 2.1. Colores principales

| Token | Hex | RGB | Uso observado |
|---|---|---|---|
| `--color-primary` | `#005196` | `0, 81, 150` | Color base de enlaces y texto azul corporativo |
| `--color-primary-strong` | `#005293` | `0, 82, 147` | Fondo del menú lateral y elementos de navegación |
| `--color-primary-dark` | `#003864` | `0, 56, 100` | Menú lateral expandido, bordes y separadores |
| `--color-title` | `#0C2979` | `12, 41, 121` | Fondo del título de página (`h1#page-title`) |
| `--color-heading` | `#0065A3` | `0, 101, 163` | Titulares de bloques y enlaces destacados |
| `--color-link-alt` | `#036` (`#003366`) | `0, 51, 102` | Enlaces de interés |
| `--color-search` | `#0A2777` | `10, 39, 119` | Cabecera de resultados de búsqueda |
| `--color-accent` | `#A41E4C` | `164, 30, 76` | Botones, paginación, banderolas y CTA |
| `--color-accent-border` | `#8C0442` | `140, 4, 66` | Borde de los botones de acento |
| `--color-accent-hover` | `#710228` | `113, 2, 40` | Fin del degradado hover de botones |
| `--color-accent-hover-2` | `#870C36` | `135, 12, 54` | Inicio del degradado hover de botones |
| `--color-accent-active` | `#540026` | `84, 0, 38` | Borde activo de botones |
| `--color-teal` | `#00A99D` | `0, 169, 157` | Hover del menú de temas (acento puntual) |
| `--color-focus` | `#3389B1` | `51, 137, 177` | Contorno de foco accesible |

### 2.2. Neutros y superficies

| Token | Hex | Uso observado |
|---|---|---|
| `--color-white` | `#FFFFFF` | Fondo base, texto sobre azul/granate |
| `--color-black` | `#0D0D0D` | Barra superior de perfiles y buscador |
| `--color-surface` | `#F2F2F2` | Fondo de contenido, resultados y bloques |
| `--color-surface-2` | `#F3F3F3` | Bloques de noticias |
| `--color-surface-3` | `#E0DCDD` | Pie de página |
| `--color-surface-4` | `#D6DAE5` | Filtros, buscadores y widgets laterales |
| `--color-surface-5` | `#DEDBDC` | Barra del menú de temas |
| `--color-surface-6` | `#EAEAEA` | Submenús laterales |
| `--color-surface-7` | `#DBE5F0` | Fondo alternativo de título de página |
| `--color-text` | `#4D4D4D` | Títulos de bloque y texto principal en superficies |
| `--color-text-muted` | `#666666` | Metadatos, fechas secundarias, etiquetas |
| `--color-text-soft` | `#999999` | Fechas y detalles de baja jerarquía |
| `--color-border` | `#E0E0E0` | Bordes suaves y separadores |
| `--color-border-strong` | `#A6A6A6` | Bordes de menús laterales |
| `--color-border-tab` | `#AAAAAA` | Bordes de pestañas |

### 2.3. Contrastes calculados (WCAG 2.1)

| Combinación | Ratio | Nivel |
|---|---:|---|
| `#005196` sobre blanco | 8.02:1 | AAA |
| `#A41E4C` sobre blanco | 7.32:1 | AAA |
| Blanco sobre `#A41E4C` | 7.32:1 | AAA |
| `#4D4D4D` sobre blanco | 8.45:1 | AAA |
| Blanco sobre `#0C2979` | 13.05:1 | AAA |
| Blanco sobre `#005293` | 7.99:1 | AAA |
| Blanco sobre `#003864` | 12.00:1 | AAA |
| `#666666` sobre `#F2F2F2` | 5.13:1 | AA |
| `#005196` sobre `#F2F2F2` | 7.17:1 | AAA |
| `#3664A2` sobre `#DBE5F0` | 4.71:1 | AA (texto grande) |
| `#808080` sobre `#E0DCDD` | **2.91:1** | **No cumple AA** |
| `#999999` sobre `#F2F2F2` | **2.54:1** | **No cumple AA** |

> **Correcciones recomendadas para Silvia:** usar `#5A5A5A` o `#4D4D4D` en lugar de `#808080` para enlaces del pie, y `#666666` en lugar de `#999999` para fechas y metadatos sobre fondos claros.

---

## 3. Tipografía

### 3.1. Familia tipográfica

La web usa exclusivamente una **pila de sistema sans-serif**:

```css
font-family: Helvetica, Arial, sans-serif;
```

Se aplica a `body`, a todos los campos de formulario (`input`, `textarea`, `select`) y a los widgets de jQuery UI. No se cargan webfonts propios; los iconos provienen de Font Awesome 4.4.0.

**Recomendación para Silvia:** mantener la pila institucional y añadir un fallback moderno sin cambiar el aspecto:

```css
font-family: "Helvetica Neue", Helvetica, Arial, "Segoe UI", sans-serif;
```

### 3.2. Escala real observada

La web usa el truco clásico `html/body { font-size: 62.5%; }` para que `1em = 10px`, y luego `#page { font-size: 1.2em; }`.

| Elemento | Regla CSS | Equivalente aproximado |
|---|---|---|
| `body` (interiores) | `font-size: 62.5%` + `#page: 1.2em` | **12 px** |
| `body.front` (portada) | `font-size: 80%` + `#page: 1.2em` | **15.36 px** |
| `body` line-height | `180%` | 21.6 px sobre 12 px |
| `body.front` line-height | `220%` | 33.8 px sobre 15.36 px |
| `h1` | `2em` / `line-height: 1.8em` | 24 px / 43.2 px |
| `h2` | `1.5em` / `line-height: 1.5em` | 18 px / 27 px |
| `h3` | `inherit` + `bold` | 12 px, negrita |
| `h4` | `1em` | 12 px |
| `h5` | `.8em` | 9.6 px |
| `h6` | `.5em` | 6 px (no reutilizar) |
| Botones | `bold 12px/2em Arial, sans-serif` | 12 px, interlineado 24 px |

### 3.3. Título de página

```css
h1#page-title {
  color: #FFFFFF;
  background-color: #0C2979;
  font-size: 1.23em;      /* ~14.8 px en interior */
  line-height: 1.5em;
  font-style: italic;
  font-weight: bold;
  padding: 0.3em 0.3em 0.3em 1em;
  margin-bottom: 1em;
}
```

Existe una variante en subportada con fondo `#DBE5F0` y texto `#3664A2`, también en cursiva y negrita. Para Silvia se recomienda **unificar en una sola variante** (preferiblemente la azul oscuro con texto blanco) para evitar inconsistencia.

### 3.4. Jerarquía y estilo

- **Titulares de bloque:** `font-weight: bold`, color `#4D4D4D`, borde inferior `1px solid #E0DDDE`.
- **Menú de perfiles:** mayúsculas, negrita, blanco sobre negro.
- **Menú de temas:** negrita, `#4E4D52` sobre gris claro.
- **Enlaces:** sin subrayado, color `#005196`; el subrayado aparece solo en algunos contextos (pie y menús laterales).
- **Cursiva:** reservada al título de página y a entradillas de notas de prensa.

---

## 4. Retícula, espaciado y contenedores

### 4.1. Retícula

El tema usa la retícula fluida **Omega de 16 columnas**:

- Ancho de columna = `(100% - 32 × 1%) / 16` aproximadamente.
- Cada `.grid-N` tiene `margin-left: 1%` y `margin-right: 1%`.
- El contenedor `.container-16` ocupa el **98%** del ancho disponible (sin ancho máximo fijo).
- Medidas clave:

| Clase | Ancho |
|---|---:|
| `.grid-4` | 23.0% |
| `.grid-6` | 35.5% |
| `.grid-8` | 48.0% |
| `.grid-12` | 73.0% |
| `.grid-13` | 79.25% |
| `.grid-16` | 98.0% |

**Para Silvia:** conservar la lógica de 16 columnas en escritorio, pero añadir un `max-width` (por ejemplo `1440px`) y centrar el contenedor para mejorar la lectura en pantallas grandes.

### 4.2. Espaciado

El CSS original usa una escala basada en `em` con equivalencias de **5 / 10 / 20 px**:

| Token propuesto | Valor | Equivalente original |
|---|---|---|
| `--space-1` | `4px` | `0.385em` |
| `--space-2` | `8px` | `0.749em` |
| `--space-3` | `12px` | — |
| `--space-4` | `16px` | — |
| `--space-5` | `24px` | `1.538em` |
| `--space-6` | `32px` | — |

### 4.3. Radios, bordes y sombras

| Elemento | Valor observado |
|---|---|
| Botones | `border-radius: 0.385em` (~5 px) |
| Tarjetas laterales | `border-radius: 0 0 15px 0` |
| Bloques redondeados | `15px` |
| Imágenes | `5px solid #FFFFFF` + `box-shadow: 1px 1px 5px rgba(0,0,0,0.99)` |
| Cabecera | `box-shadow: 0 3px 3px 0 rgba(100,100,100,0.8)` |
| Hover de listado | `box-shadow: 0 0 20px black` |

> Las sombras del original son muy intensas. Para una aplicación moderna se recomienda suavizarlas: `0 1px 2px rgba(0,0,0,.08), 0 4px 12px rgba(0,0,0,.08)`.

### 4.4. Puntos de ruptura

La hoja de estilos declara consultas en:

- `max-width: 1220px`
- `max-width: 1024px`
- `max-width: 800px` (landscape)
- `max-width: 740px`
- `max-width: 480px`
- `min-width: 1220px` (diseño *wide*)

**Para Silvia:** estandarizar en `480px`, `768px`, `1024px`, `1280px` y `1440px`.

---

## 5. Arquitectura visual de la página

```
┌──────────────────────────────────────────────────────────────────────┐
│ Barra superior negra (#0D0D0D)                                      │
│ [CIUDADANOS] [PROFESIONALES] [PROVEEDORES] [QUIÉNES SOMOS] ...  🔍  │
├──────────────────────────────────────────────────────────────────────┤
│ Cabecera blanca (95 px, sombra inferior)                            │
│ [Logo Junta]        [Logo Sanidad Castilla-La Mancha]   [Logo SESCAM]│
├──────────────────────────────────────────────────────────────────────┤
│ Menú de temas sobre gris (#DEDBDC)                                  │
│ Consejería de Sanidad · temas de navegación ·                    │
├──────────────────────────────────────────────────────────────────────┤
│ Título de página: fondo #0C2979, texto blanco, cursiva              │
├──────────────────────────────────────────────────────────────────────┤
│ Carrusel de portada a ancho completo (FlexSlider, fade)             │
├──────────────────────────────────────────────────────────────────────┤
│ Contenido en retícula de 16 columnas                                │
│ ┌───────────────────────────────┐  ┌──────────────────────────────┐ │
│ │ Bloques principales           │  │ Menú lateral / widgets       │ │
│ │ Fondo #F2F2F2, tarjetas       │  │ Azul #005293, gris #D6DAE5   │ │
│ └───────────────────────────────┘  └──────────────────────────────┘ │
├──────────────────────────────────────────────────────────────────────┤
│ Pie de página gris (#E0DCDD) con enlaces y certificados             │
└──────────────────────────────────────────────────────────────────────┘
```

### Cabecera

- **Barra de perfiles:** fondo `#0D0D0D`, texto blanco en mayúsculas y negrita, separadores `#85A9CC`. Altura de línea `3.25em`.
- **Enlaces de la barra:** padding horizontal generoso (`0.3em 2.5em`), hover con fondo negro.
- **Cabecera principal:** altura `95px`, fondo blanco, `box-shadow` inferior.
- **Logotipos:** Junta a la izquierda, Sanidad en el centro y SESCAM a la derecha. Los logos deben usar siempre los archivos oficiales, nunca recreaciones.
- **Buscador:** integrado en la barra negra; input oscuro y botón de imagen. En Silvia se recomienda un buscador con icono `lupa`, fondo blanco y borde visible para mejorar la accesibilidad.

### Menú de temas

- Fondo gris `#DEDBDC`, texto `#4E4D52` en negrita.
- Altura de línea `2.5em`.
- Hover original en verde azulado `#00A99D` con texto blanco.
- En Silvia se recomienda sustituir el hover verde por el azul corporativo o por un subrayado, para no introducir un color ajeno a la paleta principal.

### Pie de página

- Fondo `#E0DCDD`.
- Enlaces en gris `#808080` (contraste insuficiente; usar `#5A5A5A`).
- Logos de certificados y enlaces legales alineados a la derecha.

---

## 6. Componentes

### 6.1. Botón principal (CTA)

```css
.btn-primary {
  display: inline-block;
  padding: 0.3em 0.8em;
  background: #A41E4C;
  border: 1px solid #8C0442;
  border-radius: 0.385em;
  color: #FFFFFF;
  font: bold 12px/2em Arial, sans-serif;
  text-decoration: none;
  text-shadow: none;
}

.btn-primary:hover {
  background: linear-gradient(to bottom, #870C36 50%, #710228 100%);
  border-color: #540026;
}

.btn-primary:active {
  background: #A41E4C;
}
```

**Uso:** acciones primarias, “Más información”, paginación, banderolas. No usar el granate para navegación ni para texto largo.

### 6.2. Tarjeta / bloque de contenido

```css
.card {
  background: #F2F2F2;
  padding: 1.5em;
  border-radius: 0 0 15px 0;
}
```

- Título del bloque: negrita, `#4D4D4D`, con borde inferior `1px solid #E0DDDE`.
- Metadatos: `#666666`, tamaño `0.9em`.
- Separadores entre elementos: `1px solid #E0E0E0`.
- En tarjetas interactivas, hover con elevación suave, no con sombra negra de 20 px.

### 6.3. Menú lateral

```css
.side-menu {
  background: #005293;
  color: #FFFFFF;
  border-bottom: 1px solid #003864;
  border-left: 0.749em solid #003864;
}

.side-menu a {
  color: #FFFFFF;
  text-decoration: none;
  padding: 0.385em;
  display: block;
}

.side-menu .is-active {
  color: #99CCFF;
  font-weight: bold;
}

.side-menu .is-expanded {
  background: #003864;
}
```

- Nivel 1: azul `#005293`.
- Nivel expandido: azul oscuro `#003864`.
- Nivel 2/3: grises azulados `#EAEAEA`, `#DBE5F1`, `#CBDDF3`.
- El ítem activo se marca con `#99CCFF` y negrita.

### 6.4. Pestañas

- Borde inferior de la lista: `1px solid #AAAAAA`.
- Pestaña activa: fondo blanco, bordes laterales y superior `#AAAAAA`, sin borde inferior, radio superior `4px`.
- Texto normal; la activa en negrita.

### 6.5. Paginación

- Contenedor: `#4D4F53`, texto `#E0DCDD`.
- Página actual: texto negro, `1.5em`.
- Botones “primero/último”: fondo `#A41E4C`, borde `#8C0442`, radio `5px`.

### 6.6. Formularios

- Inputs: fondo blanco, borde `1px solid #848484 / #C1C1C1 / #E1E1E1`, sin radio, altura `1.8em`.
- Fuente: Arial 13 px.
- Foco: `outline` azul `#3389B1`.
- Botones de envío: mismo estilo que el botón principal granate.
- Para Silvia: añadir `:focus-visible` claro, mensajes de error con color e icono (no solo color) y etiquetas siempre visibles.

### 6.7. Carrusel de portada

- Motor: FlexSlider.
- Transición: `fade`, `600 ms`.
- Autoplay: `7000 ms`.
- Flechas: imágenes propias, situadas al `80%` de altura en portada.
- Sin controles de paginación visibles en portada.
- En Silvia: respetar `prefers-reduced-motion` y ofrecer pausa/avance manual accesible.

### 6.8. Banderolas y avisos

- Fondo granate `#A41E4C`, texto blanco.
- Forma de etiqueta con imagen de clip.
- Para Silvia: implementar como *badge* o *alert* con radios de 4–6 px, sin imágenes decorativas.

---

## 7. Iconografía

- **Font Awesome 4.4.0** vía CDN.
- Iconos usados: `fa-search` (buscador), `fa-reorder` (menú móvil).
- Redes sociales: iconos PNG de 24 × 24 px (`twitter`, `facebook`, `youtube`, `instagram`, `flickr`, `rss`).
- Acciones de documento: iconos de imprimir y PDF.
- Estilo: línea rellena, tamaño pequeño, siempre acompañando a texto o con `aria-label`.

**Para Silvia:** migrar a un set SVG (Lucide, Heroicons o Font Awesome 6) manteniendo el tamaño de 16–24 px y el trazo sobrio.

---

## 8. Movimiento e interacción

| Interacción | Comportamiento observado |
|---|---|
| Enlaces | Sin subrayado; color constante `#005196`; foco con contorno doble `#3389B1` |
| Botones | Hover con degradado granate oscuro y borde más oscuro |
| Menús desplegables | Aparición instantánea al hover; sin animación |
| Carrusel | Fundido de 600 ms cada 7 s |
| Acordeones | jQuery UI Accordion, sin animación destacada |
| Tarjetas | Hover con sombra intensa en listados |

**Para Silvia:** usar transiciones de `150–200 ms` en color, borde y sombra; evitar animaciones de layout; respetar `prefers-reduced-motion`.

---

## 9. Accesibilidad

Puntos fuertes del original:

- Enlace “Pasar al contenido principal”.
- Foco visible definido (`outline` azul).
- Contraste excelente en azules y granates principales.
- Texto escalable en `em`.
- Etiquetas `alt` en imágenes y `title` en enlaces.

Puntos a corregir en Silvia:

- **No usar** `#808080` sobre `#E0DCDD` (2.91:1) ni `#999999` sobre `#F2F2F2` (2.54:1).
- Evitar textos en mayúsculas para párrafos largos; reservarlos para navegación corta.
- Sustituir sombras negras intensas por elevaciones suaves.
- Añadir `aria-current="page"` en navegación y `aria-expanded` en desplegables.
- Mantener el foco visible también en botones y tarjetas.
- Asegurar que los estados de error no dependan solo del color.
- En el carrusel, ofrecer controles accesibles y pausa.

---

## 10. Tokens listos para usar

```css
:root {
  /* Marca */
  --color-primary: #005196;
  --color-primary-strong: #005293;
  --color-primary-dark: #003864;
  --color-title: #0C2979;
  --color-heading: #0065A3;
  --color-link-alt: #003366;
  --color-search: #0A2777;
  --color-accent: #A41E4C;
  --color-accent-border: #8C0442;
  --color-accent-hover-2: #870C36;
  --color-accent-hover: #710228;
  --color-accent-active: #540026;
  --color-teal: #00A99D;
  --color-focus: #3389B1;

  /* Neutros */
  --color-white: #FFFFFF;
  --color-black: #0D0D0D;
  --color-surface: #F2F2F2;
  --color-surface-2: #F3F3F3;
  --color-surface-3: #E0DCDD;
  --color-surface-4: #D6DAE5;
  --color-surface-5: #DEDBDC;
  --color-surface-6: #EAEAEA;
  --color-surface-7: #DBE5F0;
  --color-text: #4D4D4D;
  --color-text-muted: #666666;
  --color-text-soft: #999999;
  --color-border: #E0E0E0;
  --color-border-strong: #A6A6A6;
  --color-border-tab: #AAAAAA;

  /* Tipografía */
  --font-sans: "Helvetica Neue", Helvetica, Arial, "Segoe UI", sans-serif;
  --font-size-base: 16px;
  --font-size-sm: 14px;
  --font-size-xs: 12px;
  --font-size-lg: 18px;
  --font-size-xl: 24px;
  --font-size-2xl: 32px;
  --line-height-base: 1.6;
  --line-height-tight: 1.25;
  --font-weight-regular: 400;
  --font-weight-medium: 500;
  --font-weight-bold: 700;

  /* Espaciado */
  --space-1: 4px;
  --space-2: 8px;
  --space-3: 12px;
  --space-4: 16px;
  --space-5: 24px;
  --space-6: 32px;
  --space-7: 48px;
  --space-8: 64px;

  /* Formas */
  --radius-sm: 4px;
  --radius-md: 6px;
  --radius-lg: 12px;
  --radius-pill: 999px;

  /* Sombras */
  --shadow-sm: 0 1px 2px rgba(0, 0, 0, 0.08);
  --shadow-md: 0 1px 2px rgba(0, 0, 0, 0.06), 0 4px 12px rgba(0, 0, 0, 0.08);
  --shadow-header: 0 2px 6px rgba(0, 0, 0, 0.12);

  /* Movimiento */
  --transition-fast: 150ms ease;
  --transition-base: 200ms ease;

  /* Layout */
  --container-max: 1440px;
  --grid-columns: 16;
  --grid-gutter: 16px;
  --header-height: 96px;
}
```

### Ejemplo de aplicación

```css
body {
  font-family: var(--font-sans);
  font-size: var(--font-size-base);
  line-height: var(--line-height-base);
  color: var(--color-text);
  background: var(--color-white);
}

.page-title {
  background: var(--color-title);
  color: var(--color-white);
  font-size: var(--font-size-lg);
  font-style: italic;
  font-weight: var(--font-weight-bold);
  line-height: var(--line-height-tight);
  padding: var(--space-2) var(--space-2) var(--space-2) var(--space-4);
  margin-bottom: var(--space-4);
}

.btn-primary {
  background: var(--color-accent);
  border: 1px solid var(--color-accent-border);
  border-radius: var(--radius-sm);
  color: var(--color-white);
  font-weight: var(--font-weight-bold);
  padding: var(--space-2) var(--space-4);
  transition: background var(--transition-fast), border-color var(--transition-fast);
}

.btn-primary:hover {
  background: linear-gradient(to bottom, var(--color-accent-hover-2) 50%, var(--color-accent-hover) 100%);
  border-color: var(--color-accent-active);
}

.card {
  background: var(--color-surface);
  border-radius: 0 0 var(--radius-lg) 0;
  padding: var(--space-5);
}

.side-menu {
  background: var(--color-primary-strong);
  color: var(--color-white);
  border-left: 8px solid var(--color-primary-dark);
}

.side-menu a {
  color: var(--color-white);
  padding: var(--space-2);
  display: block;
}

.side-menu .is-active {
  color: #99CCFF;
  font-weight: var(--font-weight-bold);
}
```

---

## 11. Aplicación al proyecto Silvia

Silvia es una aplicación interna de gestión (Spring Boot + API REST) y no necesita replicar la densidad informativa de un portal público. Se propone esta adaptación:

1. **Mantener la identidad:** azul `#005196` para navegación y enlaces; granate `#A41E4C` solo para acciones primarias.
2. **Simplificar la cabecera:** una sola barra institucional con logo, nombre de la aplicación, buscador y menú de usuario. Evitar las dos barras del portal salvo que se requiera navegación corporativa.
3. **Fondo blanco + superficies `#F2F2F2`:** usar el gris para tablas, filtros y paneles, no para toda la página.
4. **Tipografía:** `"Helvetica Neue", Helvetica, Arial, "Segoe UI", sans-serif`; base 16 px; títulos 24–32 px; metadatos 14 px.
5. **Tablas de datos:** cabecera con fondo `#005293` y texto blanco; filas alternas `#FFFFFF` / `#F7F9FC`; bordes `#E0E0E0`; acciones en azul y destructivas en granate.
6. **Formularios:** etiquetas visibles, foco azul, errores con icono y texto; botón primario granate y secundario con borde azul.
7. **Estados vacíos y de carga:** usar ilustraciones o iconos lineales en azul, nunca grandes bloques de color.
8. **Responsive:** conservar la retícula de 16 columnas en escritorio y pasar a 8/4 columnas en tablet/móvil, con `max-width: 1440px`.
9. **Modo oscuro (opcional):** no está definido en la web original. Si se implementa, mantener el azul como acento y usar superficies `#101828` / `#1D2939` con texto `#F2F4F7`, validando contrastes.

---

## 12. Checklist de implementación

- [ ] Paleta centralizada en tokens CSS (o en el tema del framework).
- [ ] Tipografía de sistema con fallback `"Segoe UI"`.
- [ ] Azul `#005196` para enlaces y navegación.
- [ ] Granate `#A41E4C` exclusivo para acciones primarias.
- [ ] Foco visible `#3389B1` en todos los elementos interactivos.
- [ ] Contraste mínimo AA en textos y metadatos.
- [ ] Radios de 4–12 px; sin sombras negras intensas.
- [ ] Cabecera con sombra suave y altura consistente.
- [ ] Logos oficiales de la Junta/SESCAM sin recrear.
- [ ] Iconografía SVG coherente de 16–24 px.
- [ ] Carrusel accesible con pausa y `prefers-reduced-motion`.
- [ ] Tablas y formularios legibles en móvil.
- [ ] Revisión con el manual oficial de identidad corporativa antes de publicar.

---

## 13. Referencias

- Portal analizado: [https://sanidad.castillalamancha.es/](https://sanidad.castillalamancha.es/)
- Manual de identidad corporativa SESCAM: [https://sanidad.castillalamancha.es/files/identidad_corporativa_sescam.pdf](https://sanidad.castillalamancha.es/files/identidad_corporativa_sescam.pdf)
- Junta de Comunidades de Castilla-La Mancha: [https://www.castillalamancha.es](https://www.castillalamancha.es)
- WCAG 2.1: [https://www.w3.org/TR/WCAG21/](https://www.w3.org/TR/WCAG21/)

> **Nota legal:** los logotipos, marcas y recursos gráficos de la Junta de Comunidades de Castilla-La Mancha y del SESCAM son propiedad de sus titulares. Este documento solo recoge valores de estilo observados con fines de referencia y coherencia visual.
