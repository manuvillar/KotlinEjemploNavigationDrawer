# KotlinEjemploNavigationDrawer

Ejemplo de clase de **Programación Multimedia y Dispositivos Móviles** (2º DAM, IES Oretania).  
Tema 6 «Navegación y menús», apartado 6.4: **Navigation Drawer** (menú lateral) con el componente **Navigation**.

La app tiene tres pantallas (**Inicio**, **Galería** y **Ajustes**) y un menú lateral para ir de una a otra. Nada más: el objetivo es ver cómo se monta el drawer, sin código de relleno.

## Qué hace la app

- Al abrirla se ve **Inicio**, con el botón **☰** en la barra de la app.
- El menú lateral se abre con el botón ☰ o **deslizando el dedo desde el borde izquierdo**.
- El menú tiene una **cabecera** (avatar, nombre y correo) y los tres **destinos**.
- Al pulsar un destino: se carga su pantalla, la barra muestra su título, el elemento queda **marcado** y el menú se cierra.
- Con el menú abierto, el botón **Atrás** lo cierra (no sale de la app).

## Cómo funciona (las claves)

| Pieza | Dónde | Qué hay que saber |
|---|---|---|
| `DrawerLayout` | `activity_main.xml` (raíz) | Dos hijos: **1.º el contenido**, **2.º el `NavigationView`**. Si se ponen al revés, el menú queda tapado. |
| `NavigationView` | `activity_main.xml` | `layout_gravity="start"` (sale por la izquierda), `app:headerLayout` (cabecera) y `app:menu` (elementos). |
| `menu_drawer.xml` | `res/menu` | **El id de cada elemento es el id de un destino** del `nav_graph`. Es lo que conecta el menú con las pantallas. |
| `nav_graph.xml` | `res/navigation` | Los tres fragmentos. `android:label` es el título de la barra. No hacen falta acciones. |
| `AppBarConfiguration` | `MainActivity` | Destinos principales **+ `drawerLayout`**: en ellos la barra muestra ☰ en lugar de la flecha Arriba. |
| `setupActionBarWithNavController()` | `MainActivity` | Título del destino y botón ☰ en la barra. |
| `navView.setupWithNavController()` | `MainActivity` | Navegar al pulsar, marcar el elemento y cerrar el menú. |
| `onSupportNavigateUp()` | `MainActivity` | **Obligatorio**: sin él, el botón ☰ aparece pero no hace nada. |
| `OnBackPressedCallback` | `MainActivity` | Atrás cierra el menú si está abierto (`onBackPressed()` está obsoleto). |
| `NavHeaderBinding` | `MainActivity` | La cabecera tiene su propio binding: `NavHeaderBinding.bind(navView.getHeaderView(0))`. |

**Insets:** el bloque de insets se aplica al **contenido** (`@+id/main`), no al `DrawerLayout`, y devuelve `WindowInsetsCompat.CONSUMED`. El `NavigationView` gestiona sus propios insets.

## Dependencias

En `gradle/libs.versions.toml`:

```toml
[versions]
navigation = "2.10.2"

[libraries]
androidx-navigation-fragment-ktx = { group = "androidx.navigation", name = "navigation-fragment-ktx", version.ref = "navigation" }
androidx-navigation-ui-ktx = { group = "androidx.navigation", name = "navigation-ui-ktx", version.ref = "navigation" }
```

En `app/build.gradle.kts`:

```kotlin
implementation(libs.androidx.navigation.fragment.ktx)  // NavHostFragment y NavController
implementation(libs.androidx.navigation.ui.ktx)        // Conexión con la barra y el menú lateral
```

`NavigationView`, `MaterialToolbar` y `DrawerLayout` vienen con la librería **Material**, que ya está en el proyecto. Y, como siempre, `viewBinding = true` en `buildFeatures`.

## Estructura

```
app/src/main/
├── java/es/iesoretania/navigationdrawer/
│   ├── MainActivity.kt        ← toda la configuración del drawer
│   ├── InicioFragment.kt
│   ├── GaleriaFragment.kt
│   └── AjustesFragment.kt
└── res/
    ├── layout/
    │   ├── activity_main.xml  ← DrawerLayout (contenido + NavigationView)
    │   ├── nav_header.xml     ← cabecera del menú
    │   └── fragment_*.xml
    ├── menu/menu_drawer.xml   ← elementos del menú (ids = ids de destinos)
    ├── navigation/nav_graph.xml
    └── drawable/              ← iconos (New > Vector Asset)
```

## Errores típicos

- **El botón ☰ no hace nada** → falta `onSupportNavigateUp()`.
- **Sale la flecha Arriba en vez de ☰** → ese destino no está en el `setOf(...)` de `AppBarConfiguration`, o no se ha pasado el `drawerLayout`.
- **Pulso un elemento y no navega** → su id no coincide con el id del destino en `nav_graph.xml`.
- **El menú sale por debajo del contenido** → el `NavigationView` no es el último hijo del `DrawerLayout`.
- **La app se cierra al arrancar con «does not have an ActionBar»** → el tema debe ser `NoActionBar` (usamos nuestra `MaterialToolbar`).

## Requisitos

- Android Studio con JDK 17 o superior (compatible con JDK 25) como Gradle JDK.
- Gradle 9.6.1 · AGP 9.5.2 (Kotlin integrado) · compileSdk / targetSdk 36 · minSdk 24 · Navigation 2.10.2.

## Más información

- [Navigation Drawer (documentación de Android)](https://developer.android.com/develop/ui/views/components/navigation-drawer)
- [Conectar componentes de interfaz con NavigationUI](https://developer.android.com/guide/navigation/integrations/ui)
