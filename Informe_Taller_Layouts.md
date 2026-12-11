# Taller práctico: Layouts en Android Studio

**Estudiante:** Luis Alejandro Aguilar Solano
**Asignatura:** Plataformas Moviles
**Fecha:** 11 de diciembre de 2026
**Repositorio:** https://github.com/LuisAg1256/ProyectoAndroidStudio
**Entorno:** Android Studio, plantilla *Empty Views Activity* (Kotlin)

---

## Índice

1. [Objetivo](#1-objetivo)
2. [Organización del proyecto](#2-organización-del-proyecto)
3. [Configuración base: botonera principal](#3-configuración-base-botonera-principal)
4. [Ejercicio 1: LinearLayout](#4-ejercicio-1-linearlayout--tarjeta-de-perfil)
5. [Ejercicio 2: RelativeLayout](#5-ejercicio-2-relativelayout--tarjeta-de-noticia)
6. [Ejercicio 3: ConstraintLayout](#6-ejercicio-3-constraintlayout--pantalla-de-login)
7. [Ejercicio 4: FrameLayout](#7-ejercicio-4-framelayout--ícono-con-insignia)
8. [Ejercicio 5: GridLayout](#8-ejercicio-5-gridlayout--calculadora-básica)
9. [Preguntas de verificación](#9-preguntas-de-verificación)
10. [Conclusiones y recomendaciones](#10-conclusiones-y-recomendaciones)

---

## 1. Objetivo

Investigar y aplicar los principales tipos de layouts de Android Studio (LinearLayout, RelativeLayout, ConstraintLayout, FrameLayout y GridLayout) para construir interfaces de usuario funcionales, ordenadas y adaptables a distintos tamaños de pantalla.

## 2. Organización del proyecto

Sobre el proyecto desarrollado en clases se asignó **una ventana (Activity) por ejercicio**, y cada una se abre desde un botón de la pantalla principal.

| Ejercicio | Layout | Activity | Archivo XML |
|---|---|---|---|
| 1 | LinearLayout | `Ejercicio1Activity` | `ejercicio1.xml` |
| 2 | RelativeLayout | `Ejercicio2Activity` | `ejercicio2.xml` |
| 3 | ConstraintLayout | `Ejercicio3Activity` | `ejercicio3.xml` |
| 4 | FrameLayout | `Ejercicio4Activity` | `ejercicio4.xml` (+ `banner_fondo.xml`) |
| 5 | GridLayout | `Ejercicio5Activity` | `ejercicio5.xml` |

Rutas dentro del proyecto:

- Código Kotlin: `app/src/main/java/com/example/myapplication/`
- Layouts: `app/src/main/res/layout/`
- Drawable: `app/src/main/res/drawable/banner_fondo.xml`

---

## 3. Configuración base: botonera principal

### 3.1 `activity_main.xml`

Se rediseñó la pantalla principal dentro de un `ScrollView` para que quepan los cinco botones nuevos, conservando los botones y los íconos que ya existían.

```xml
<?xml version="1.0" encoding="utf-8"?>
<ScrollView xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:tools="http://schemas.android.com/tools"
    android:id="@+id/main"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="#FFFFFF"
    android:fillViewport="true"
    tools:context=".MainActivity">

    <LinearLayout
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:orientation="vertical"
        android:padding="24dp">

        <TextView
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:layout_marginTop="16dp"
            android:gravity="center"
            android:text="ANDROID APP"
            android:textColor="#5338BC"
            android:textSize="28sp"
            android:textStyle="bold" />

        <LinearLayout
            android:layout_width="match_parent"
            android:layout_height="80dp"
            android:layout_marginVertical="16dp"
            android:gravity="center"
            android:orientation="horizontal"
            android:weightSum="3">

            <ImageView
                android:layout_width="0dp"
                android:layout_height="56dp"
                android:layout_weight="1"
                android:contentDescription="Icono Cámara"
                android:src="@android:drawable/ic_menu_camera" />

            <ImageView
                android:layout_width="0dp"
                android:layout_height="56dp"
                android:layout_weight="1"
                android:contentDescription="Icono Mapa"
                android:src="@android:drawable/ic_menu_mapmode" />

            <ImageView
                android:layout_width="0dp"
                android:layout_height="56dp"
                android:layout_weight="1"
                android:contentDescription="Icono Galería"
                android:src="@android:drawable/ic_menu_gallery" />
        </LinearLayout>

        <Button
            android:id="@+id/button3"
            android:layout_width="match_parent"
            android:layout_height="56dp"
            android:layout_marginBottom="8dp"
            android:text="Clase 2 (GPS)"
            android:textSize="16sp" />

        <Button
            android:id="@+id/button"
            android:layout_width="match_parent"
            android:layout_height="56dp"
            android:layout_marginBottom="24dp"
            android:text="Navegar al Home"
            android:textSize="16sp" />

        <TextView
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:layout_marginBottom="8dp"
            android:text="Taller de Layouts"
            android:textSize="18sp"
            android:textStyle="bold" />

        <Button
            android:id="@+id/btnEjercicio1"
            android:layout_width="match_parent"
            android:layout_height="56dp"
            android:layout_marginBottom="8dp"
            android:text="Ejercicio 1: LinearLayout" />

        <Button
            android:id="@+id/btnEjercicio2"
            android:layout_width="match_parent"
            android:layout_height="56dp"
            android:layout_marginBottom="8dp"
            android:text="Ejercicio 2: RelativeLayout" />

        <Button
            android:id="@+id/btnEjercicio3"
            android:layout_width="match_parent"
            android:layout_height="56dp"
            android:layout_marginBottom="8dp"
            android:text="Ejercicio 3: ConstraintLayout" />

        <Button
            android:id="@+id/btnEjercicio4"
            android:layout_width="match_parent"
            android:layout_height="56dp"
            android:layout_marginBottom="8dp"
            android:text="Ejercicio 4: FrameLayout" />

        <Button
            android:id="@+id/btnEjercicio5"
            android:layout_width="match_parent"
            android:layout_height="56dp"
            android:text="Ejercicio 5: GridLayout" />
    </LinearLayout>
</ScrollView>
```

### 3.2 `MainActivity.kt`

Cada botón de la botonera abre su ejercicio mediante un `Intent`.

```kotlin
package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        aplicarInsets(findViewById(R.id.main))

        // Botón para ir a Home2
        findViewById<Button>(R.id.button).setOnClickListener {
            startActivity(Intent(this, Home2::class.java))
        }

        // Botonera del taller: cada botón abre un ejercicio
        val ejercicios = mapOf(
            R.id.btnEjercicio1 to Ejercicio1Activity::class.java,
            R.id.btnEjercicio2 to Ejercicio2Activity::class.java,
            R.id.btnEjercicio3 to Ejercicio3Activity::class.java,
            R.id.btnEjercicio4 to Ejercicio4Activity::class.java,
            R.id.btnEjercicio5 to Ejercicio5Activity::class.java
        )
        for ((idBoton, actividad) in ejercicios) {
            findViewById<Button>(idBoton).setOnClickListener {
                startActivity(Intent(this, actividad))
            }
        }
    }
}
```

### 3.3 `Utils.kt`

Función auxiliar que respeta las barras del sistema (modo *edge-to-edge*) sin perder el padding definido en el XML.

```kotlin
package com.example.myapplication

import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

// Suma el espacio de las barras del sistema al padding que ya tenga la vista
fun AppCompatActivity.aplicarInsets(vista: View) {
    val l = vista.paddingLeft
    val t = vista.paddingTop
    val r = vista.paddingRight
    val b = vista.paddingBottom
    ViewCompat.setOnApplyWindowInsetsListener(vista) { v, insets ->
        val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
        v.setPadding(l + bars.left, t + bars.top, r + bars.right, b + bars.bottom)
        insets
    }
}
```

### 3.4 Activities de los ejercicios

Las cinco son idénticas salvo por el número. Ejemplo (`Ejercicio1Activity.kt`):

```kotlin
package com.example.myapplication

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class Ejercicio1Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.ejercicio1)
        aplicarInsets(findViewById(R.id.main))
    }
}
```

### 3.5 `AndroidManifest.xml`

Registro de las cinco nuevas Activities:

```xml
<?xml version="1.0" encoding="utf-8"?>
<manifest xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:tools="http://schemas.android.com/tools">

    <application
        android:allowBackup="true"
        android:dataExtractionRules="@xml/data_extraction_rules"
        android:fullBackupContent="@xml/backup_rules"
        android:icon="@mipmap/ic_launcher"
        android:label="@string/app_name"
        android:roundIcon="@mipmap/ic_launcher_round"
        android:supportsRtl="true"
        android:theme="@style/Theme.MyApplication">
        <activity
            android:name=".MainActivity"
            android:exported="true"
            android:windowSoftInputMode="adjustResize">
            <intent-filter>
                <action android:name="android.intent.action.MAIN" />

                <category android:name="android.intent.category.LAUNCHER" />
            </intent-filter>
        </activity>
        <activity
            android:name=".Home2"
            android:exported="false"
            android:windowSoftInputMode="adjustResize" />
        <activity
            android:name=".Ejercicio1Activity"
            android:exported="false" />
        <activity
            android:name=".Ejercicio2Activity"
            android:exported="false" />
        <activity
            android:name=".Ejercicio3Activity"
            android:exported="false" />
        <activity
            android:name=".Ejercicio4Activity"
            android:exported="false" />
        <activity
            android:name=".Ejercicio5Activity"
            android:exported="false" />
    </application>

</manifest>
```

> **Captura principal:** Pantalla principal con la botonera del taller
<img width="301" height="660" alt="image" src="https://github.com/user-attachments/assets/9a7f64a2-0973-41d4-8527-3df48f9dae5e" />

---

## 4. Ejercicio 1: LinearLayout — Tarjeta de perfil

**Meta:** tarjeta de perfil con foto, nombre, carrera y botones del mismo ancho.
**Conceptos:** `orientation`, `gravity`, `layout_weight`, `layout_marginTop`, layouts anidados.

### Código (`ejercicio1.xml`, con las tareas 3 y 4 aplicadas)

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@+id/main"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="#FFFFFF"
    android:gravity="center_horizontal"
    android:orientation="vertical"
    android:padding="24dp">

    <ImageView
        android:layout_width="120dp"
        android:layout_height="120dp"
        android:contentDescription="Foto de perfil"
        android:src="@mipmap/ic_launcher_round" />

    <TextView
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_marginTop="16dp"
        android:text="Luis Aguilar"
        android:textSize="22sp"
        android:textStyle="bold" />

    <TextView
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Estudiante de Computación · UTPL"
        android:textSize="14sp" />

    <!-- Tarea 4: biografía limitada a 3 líneas -->
    <TextView
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:layout_marginTop="16dp"
        android:ellipsize="end"
        android:gravity="center"
        android:maxLines="3"
        android:text="Apasionado por el desarrollo de aplicaciones móviles. Me gusta aprender tecnologías nuevas, trabajar en equipo y construir interfaces claras y funcionales. En mis ratos libres practico deporte y exploro proyectos de código abierto."
        android:textSize="14sp" />

    <LinearLayout
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:layout_marginTop="24dp"
        android:orientation="horizontal">

        <Button
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_weight="1"
            android:text="Seguir" />

        <!-- Tarea 2: prueba cambiando este layout_weight a 2 -->
        <Button
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_marginStart="8dp"
            android:layout_weight="1"
            android:text="Mensaje" />

        <!-- Tarea 3: tercer botón con el mismo peso que "Seguir" -->
        <Button
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_marginStart="8dp"
            android:layout_weight="1"
            android:text="Compartir" />
    </LinearLayout>
</LinearLayout>
```

>  **Captura ejercicio1:** Ejercicio 1 ejecutándose en el emulador (3 botones iguales y biografía de 3 líneas)
<img width="874" height="751" alt="image" src="https://github.com/user-attachments/assets/cb865573-1a43-4840-b602-995f1fd8eb93" />

### Resolución de tareas

1. **Botones del mismo ancho:** se verificó que "Seguir" y "Mensaje" ocupan el mismo ancho. Ambos tienen `layout_width="0dp"` y `layout_weight="1"`, por lo que se reparten el espacio por igual.
2. **`layout_weight="2"` en el segundo botón:** el botón "Mensaje" pasa a ocupar el **doble** de ancho que "Seguir". El espacio disponible se reparte en proporción a los pesos (1 : 2), es decir, 1/3 y 2/3. Funciona así porque el ancho es `0dp`: el tamaño depende solo del peso y no del contenido.
3. **Botón "Compartir":** se agregó un tercer botón con `layout_weight="1"`, igual que "Seguir". Los tres comparten el ancho en partes iguales (1/3 cada uno).
4. **Biografía:** se agregó un `TextView` con `android:maxLines="3"` y `android:ellipsize="end"`. Si el texto supera las tres líneas, se corta y termina en "…".

---

## 5. Ejercicio 2: RelativeLayout — Tarjeta de noticia

**Meta:** tarjeta con imagen a la izquierda, título y fecha a su derecha y botón "Leer más" alineado al final.
**Conceptos:** `layout_toEndOf`, `layout_below`, `layout_alignParentEnd`, `id`.

### Código (`ejercicio2.xml`, con las tareas 1 y 2 aplicadas)

```xml
<?xml version="1.0" encoding="utf-8"?>
<RelativeLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@+id/main"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="#FFFFFF"
    android:padding="16dp">

    <ImageView
        android:id="@+id/imgNoticia"
        android:layout_width="80dp"
        android:layout_height="80dp"
        android:contentDescription="Imagen de la noticia"
        android:src="@mipmap/ic_launcher" />

    <TextView
        android:id="@+id/tvTitulo"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:layout_marginStart="12dp"
        android:layout_toEndOf="@id/imgNoticia"
        android:text="Título de la noticia"
        android:textSize="18sp"
        android:textStyle="bold" />

    <TextView
        android:id="@+id/tvFecha"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_below="@id/tvTitulo"
        android:layout_marginStart="12dp"
        android:layout_toEndOf="@id/imgNoticia"
        android:text="11 de diciembre de 2026" />

    <!-- Tarea 1: autor debajo de la fecha -->
    <TextView
        android:id="@+id/tvAutor"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_below="@id/tvFecha"
        android:layout_marginStart="12dp"
        android:layout_toEndOf="@id/imgNoticia"
        android:text="Por: Luis Aguilar"
        android:textStyle="italic" />

    <!-- Tarea 2: alineado al borde inferior de la imagen -->
    <Button
        android:id="@+id/btnLeer"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_alignBottom="@id/imgNoticia"
        android:layout_alignParentEnd="true"
        android:text="Leer más" />
</RelativeLayout>
```

> 📷 **Captura ejercicio2:** Ejercicio 2 ejecutándose en el emulador
<img width="891" height="774" alt="image" src="https://github.com/user-attachments/assets/9274a405-8ecc-4ce5-a7ff-966d23d54a1c" />


### Resolución de tareas

1. **Autor:** se agregó `tvAutor` con `layout_below="@id/tvFecha"` y `layout_toEndOf="@id/imgNoticia"`, de modo que queda debajo de la fecha y a la derecha de la imagen.
2. **Botón alineado al borde inferior de la imagen:** se reemplazó `layout_below` por `layout_alignBottom="@id/imgNoticia"`, manteniendo `layout_alignParentEnd="true"`. Así el borde inferior del botón coincide con el de la imagen, en el extremo derecho.
3. **Reflexión, ¿qué pasa si se elimina el `id` de la imagen?** En RelativeLayout las posiciones son **relativas a otras vistas**, y esa referencia se hace por `id`. Si `imgNoticia` no tiene id, atributos como `layout_toEndOf="@id/imgNoticia"` no tienen a qué apuntar (el proyecto ni siquiera compila porque el recurso no existe). Si se quitan también esas referencias, las vistas pierden su punto de anclaje y se apilan en la esquina superior izquierda, superpuestas.

---

## 6. Ejercicio 3: ConstraintLayout — Pantalla de login

**Meta:** pantalla de inicio de sesión con título, dos campos de texto, botón y enlace de registro, centrados y adaptables.
**Conceptos:** restricciones horizontales y verticales, `0dp` (*match constraint*), márgenes entre vistas.

### Código (`ejercicio3.xml`, con las tareas 1, 2 y 3 aplicadas)

```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- ScrollView: permite usar la pantalla en horizontal sin que se corte el contenido -->
<ScrollView xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@+id/main"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="#FFFFFF"
    android:fillViewport="true">

    <androidx.constraintlayout.widget.ConstraintLayout xmlns:app="http://schemas.android.com/apk/res-auto"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:padding="24dp">

        <!-- Tarea 3: guía vertical al 50 % -->
        <androidx.constraintlayout.widget.Guideline
            android:id="@+id/guideline50"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:orientation="vertical"
            app:layout_constraintGuide_percent="0.5" />

        <TextView
            android:id="@+id/tvTitulo"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:layout_marginTop="32dp"
            android:text="Iniciar sesión"
            android:textSize="28sp"
            android:textStyle="bold"
            app:layout_constraintEnd_toEndOf="parent"
            app:layout_constraintStart_toStartOf="parent"
            app:layout_constraintTop_toTopOf="parent" />

        <EditText
            android:id="@+id/etCorreo"
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_marginTop="32dp"
            android:hint="Correo electrónico"
            android:inputType="textEmailAddress"
            app:layout_constraintEnd_toEndOf="parent"
            app:layout_constraintStart_toStartOf="parent"
            app:layout_constraintTop_toBottomOf="@id/tvTitulo" />

        <EditText
            android:id="@+id/etClave"
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_marginTop="16dp"
            android:hint="Contraseña"
            android:inputType="textPassword"
            app:layout_constraintEnd_toEndOf="parent"
            app:layout_constraintStart_toStartOf="parent"
            app:layout_constraintTop_toBottomOf="@id/etCorreo" />

        <!-- Tarea 2: casilla Recordarme -->
        <CheckBox
            android:id="@+id/cbRecordarme"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:layout_marginTop="8dp"
            android:text="Recordarme"
            app:layout_constraintStart_toStartOf="parent"
            app:layout_constraintTop_toBottomOf="@id/etClave" />

        <Button
            android:id="@+id/btnIngresar"
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_marginTop="16dp"
            android:layout_marginEnd="8dp"
            android:text="Ingresar"
            app:layout_constraintEnd_toStartOf="@id/guideline50"
            app:layout_constraintStart_toStartOf="parent"
            app:layout_constraintTop_toBottomOf="@id/cbRecordarme" />

        <Button
            android:id="@+id/btnCancelar"
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_marginStart="8dp"
            android:text="Cancelar"
            app:layout_constraintEnd_toEndOf="parent"
            app:layout_constraintStart_toEndOf="@id/guideline50"
            app:layout_constraintTop_toTopOf="@id/btnIngresar" />

        <TextView
            android:id="@+id/tvRegistro"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:layout_marginTop="16dp"
            android:text="¿No tienes cuenta? Regístrate"
            app:layout_constraintEnd_toEndOf="parent"
            app:layout_constraintStart_toStartOf="parent"
            app:layout_constraintTop_toBottomOf="@id/btnIngresar" />
    </androidx.constraintlayout.widget.ConstraintLayout>
</ScrollView>
```

> 📷 **Captura ejercicio3_vertical:** Ejercicio 3 en vertical

<img width="868" height="735" alt="image" src="https://github.com/user-attachments/assets/3d4c8e56-9c27-4820-962b-bff465285658" />

> 📷 **Captura ejercicio3_horizontal:** Ejercicio 3 girado a horizontal (con ScrollView)
<img width="871" height="725" alt="image" src="https://github.com/user-attachments/assets/6a4ac807-0f1b-4d13-8a6c-020024af5894" />


### Resolución de tareas

1. **Rotación a horizontal:** con el código base la pantalla **no era del todo usable**, porque en horizontal hay poca altura y el contenido (título, dos campos, botón y enlace) queda cortado. Se solucionó envolviendo el `ConstraintLayout` en un `ScrollView` con `fillViewport="true"` y reduciendo el margen superior del título de 64dp a 32dp. Ahora todo es accesible desplazándose.
2. **CheckBox "Recordarme":** se agregó `cbRecordarme` con `layout_constraintTop_toBottomOf="@id/etClave"` y se actualizó el botón para que su restricción superior apunte al checkbox (`@id/cbRecordarme`) en lugar de la contraseña.
3. **Guideline al 50 %:** se creó una `Guideline` vertical con `layout_constraintGuide_percent="0.5"`. "Ingresar" se restringe desde el borde izquierdo hasta la guía (`layout_constraintEnd_toStartOf`), y "Cancelar" desde la guía hasta el borde derecho (`layout_constraintStart_toEndOf`). Con un margen de 8dp a cada lado de la guía, quedan lado a lado y del mismo ancho.
4. **Eliminar una restricción horizontal:** al quitar, por ejemplo, `layout_constraintEnd_toEndOf="parent"` de un `EditText`, la vista deja de estar anclada por ese lado. Con ancho `0dp` ya no se estira hasta el borde derecho y queda con un ancho incorrecto o pegada al borde izquierdo. Conclusión: en ConstraintLayout cada vista necesita **al menos una restricción horizontal y una vertical** para quedar posicionada; si faltan, el layout se comporta de forma impredecible en distintos tamaños de pantalla.

---

## 7. Ejercicio 4: FrameLayout — Ícono con insignia

**Meta:** superponer un contador de notificaciones sobre un ícono.
**Conceptos:** apilamiento de vistas y `layout_gravity`.

### Código (`ejercicio4.xml`, con las tareas 1 y 3 aplicadas)

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@+id/main"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="#FFFFFF"
    android:orientation="vertical"
    android:padding="16dp">

    <TextView
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Ejemplo 1: ícono con insignia"
        android:textSize="16sp"
        android:textStyle="bold" />

    <FrameLayout
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_margin="32dp">

        <ImageView
            android:layout_width="100dp"
            android:layout_height="100dp"
            android:contentDescription="Ícono de mensajes"
            android:src="@mipmap/ic_launcher" />

        <!-- Tarea 1: esquina inferior derecha (el original era top|end) -->
        <TextView
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:layout_gravity="bottom|end"
            android:background="#E53935"
            android:padding="6dp"
            android:text="3"
            android:textColor="#FFFFFF"
            android:textStyle="bold" />
    </FrameLayout>

    <!-- Tarea 3: banner con imagen de fondo y texto centrado encima -->
    <TextView
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Ejemplo 2: banner"
        android:textSize="16sp"
        android:textStyle="bold" />

    <FrameLayout
        android:layout_width="match_parent"
        android:layout_height="180dp"
        android:layout_marginTop="12dp">

        <ImageView
            android:layout_width="match_parent"
            android:layout_height="match_parent"
            android:contentDescription="Fondo del banner"
            android:scaleType="centerCrop"
            android:src="@drawable/banner_fondo" />

        <TextView
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:layout_gravity="center"
            android:text="Bienvenido a mi app"
            android:textColor="#FFFFFF"
            android:textSize="24sp"
            android:textStyle="bold" />
    </FrameLayout>
</LinearLayout>
```

`banner_fondo.xml` (imagen de fondo del banner, en `res/drawable`):

```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android"
    android:shape="rectangle">
    <gradient
        android:angle="45"
        android:endColor="#8566E2"
        android:startColor="#5338BC" />
</shape>
```

> 📷 **Captura ejercicio4:** Ejercicio 4 ejecutándose en el emulador (insignia y banner)
<img width="295" height="661" alt="image" src="https://github.com/user-attachments/assets/8c3c699c-8912-4e7e-bdc9-d2529db323fc" />


### Resolución de tareas

1. **Insignia en la esquina inferior derecha:** se cambió `layout_gravity` de `top|end` a `bottom|end`.
2. **Cambiar el orden de las vistas:** queda al frente la vista que aparece **después** en el XML. FrameLayout dibuja sus hijos en orden, de modo que el último se pinta encima de los anteriores. Si la insignia se declara antes que la imagen, la imagen la tapa y la insignia deja de verse.
3. **Banner:** se creó un segundo `FrameLayout` de ancho completo con un `ImageView` de fondo (`banner_fondo`, con `scaleType="centerCrop"`) y un `TextView` con `layout_gravity="center"` encima, con texto blanco.

---

## 8. Ejercicio 5: GridLayout — Calculadora básica

**Meta:** teclado de una calculadora de 4 columnas.
**Conceptos:** `columnCount`, `layout_columnWeight`, `layout_columnSpan`.

### Código (`ejercicio5.xml`, con las tareas 1, 2 y 3 aplicadas)

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@+id/main"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="#FFFFFF"
    android:orientation="vertical"
    android:padding="8dp">

    <!-- Tarea 3: pantalla de la calculadora -->
    <TextView
        android:id="@+id/tvPantalla"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:layout_marginBottom="8dp"
        android:gravity="end"
        android:maxLines="1"
        android:padding="16dp"
        android:text="0"
        android:textSize="40sp" />

    <GridLayout
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:columnCount="4">

        <Button
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_columnWeight="1"
            android:text="7" />

        <Button
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_columnWeight="1"
            android:text="8" />

        <Button
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_columnWeight="1"
            android:text="9" />

        <Button
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_columnWeight="1"
            android:text="÷" />

        <Button
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_columnWeight="1"
            android:text="4" />

        <Button
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_columnWeight="1"
            android:text="5" />

        <Button
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_columnWeight="1"
            android:text="6" />

        <Button
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_columnWeight="1"
            android:text="×" />

        <Button
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_columnWeight="1"
            android:text="1" />

        <Button
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_columnWeight="1"
            android:text="2" />

        <Button
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_columnWeight="1"
            android:text="3" />

        <Button
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_columnWeight="1"
            android:text="-" />

        <Button
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_columnWeight="2"
            android:layout_columnSpan="2"
            android:text="0" />

        <Button
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_columnWeight="1"
            android:text="." />

        <Button
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_columnWeight="1"
            android:text="+" />

        <Button
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_columnWeight="2"
            android:layout_columnSpan="2"
            android:text="C" />

        <Button
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_columnWeight="2"
            android:layout_columnSpan="2"
            android:text="=" />
    </GridLayout>
</LinearLayout>
```

> 📷 **Captura ejercicio5:** Ejercicio 5 ejecutándose en el emulador
<img width="874" height="742" alt="image" src="https://github.com/user-attachments/assets/f748e126-1ed9-47e1-8b5f-fe7b77af65b3" />


### Resolución de tareas

1. **Teclado completo:** se agregaron las filas `4 5 6 ×`, `1 2 3 -`, y las teclas `.`, `+`, `C` y `=`. La distribución final es:

   | | Col 1 | Col 2 | Col 3 | Col 4 |
   |---|---|---|---|---|
   | Fila 1 | 7 | 8 | 9 | ÷ |
   | Fila 2 | 4 | 5 | 6 | × |
   | Fila 3 | 1 | 2 | 3 | - |
   | Fila 4 | 0 (2 col.) | | . | + |
   | Fila 5 | C (2 col.) | | = (2 col.) | |

2. **"=" ocupa dos columnas:** se usó `layout_columnSpan="2"` junto con `layout_columnWeight="2"`, de modo que la suma de pesos de cada fila sea 4 y el ancho se reparta de forma pareja.
3. **Pantalla:** se agregó `tvPantalla` encima del teclado, con `gravity="end"` (texto alineado a la derecha) y `textSize="40sp"`.

---

## 9. Preguntas de verificación

**1. ¿Qué ventaja ofrece ConstraintLayout frente a anidar varios LinearLayout?**
Permite construir pantallas complejas con una **jerarquía plana**, sin anidar layouts. Menos niveles significa menos mediciones y dibujados, mejor rendimiento y un XML más fácil de leer y modificar. Además, las restricciones se adaptan mejor a distintos tamaños de pantalla.

**2. ¿Para qué sirve usar `0dp` junto con `layout_weight`?**
El `0dp` indica que el tamaño en ese eje **no depende del contenido**, y el `layout_weight` reparte el espacio disponible en proporción a los pesos. Si se usara `wrap_content` o `match_parent`, el espacio base ya estaría ocupado y el reparto no sería el esperado. Además es más eficiente, porque el sistema no tiene que medir la vista dos veces.

**3. ¿Cuál es la diferencia entre `gravity` y `layout_gravity`?**
`gravity` alinea el **contenido dentro de la propia vista** (por ejemplo, el texto dentro de un `TextView`). `layout_gravity` alinea **la vista dentro de su contenedor padre**.

**4. ¿Por qué se recomienda usar dp para medidas y sp para texto?**
El **dp** (*density-independent pixels*) mantiene un tamaño físico similar en pantallas con distinta densidad de píxeles. El **sp** (*scale-independent pixels*) funciona igual, pero además respeta el tamaño de fuente que el usuario configuró en el sistema, lo que mejora la accesibilidad.

**5. ¿Qué problema genera anidar demasiados layouts y cómo se puede evitar?**
Cada nivel de anidación obliga a medir y dibujar las vistas varias veces, lo que **ralentiza la interfaz**, consume más memoria y hace que el XML sea difícil de mantener. Se evita usando **ConstraintLayout** para jerarquías planas, eliminando contenedores innecesarios y revisando la estructura con el *Layout Inspector*.

---

## 10. Conclusiones y recomendaciones

### Conclusiones

- Cada layout resuelve mejor un tipo de problema: **LinearLayout** para apilar y repartir espacio, **RelativeLayout** para relaciones simples entre vistas, **ConstraintLayout** para pantallas complejas, **FrameLayout** para superponer elementos y **GridLayout** para cuadrículas.
- **ConstraintLayout** fue el más flexible y el que mejor se adapta a distintos tamaños de pantalla, pero exige que cada vista tenga restricciones completas en ambos ejes.
- El uso de `0dp` con pesos (`layout_weight` / `layout_columnWeight`) permite repartir el espacio de forma proporcional y adaptable, sin fijar medidas.
- Probar la aplicación en **orientación horizontal** reveló problemas que no se ven en vertical; un `ScrollView` es una solución simple para mantener la pantalla usable.
- Organizar el proyecto con una Activity por ejercicio, abierta desde una botonera principal, facilitó probar y comparar cada layout por separado.

### Recomendaciones

- Usar **ConstraintLayout** como layout principal en pantallas con varios elementos y reservar los demás para casos sencillos.
- Medir en **dp** y escribir texto en **sp**; evitar valores fijos en píxeles.
- Mantener la jerarquía de vistas **lo más plana posible** y revisarla con el *Layout Inspector*.
- Probar siempre en distintos tamaños de pantalla y en ambas orientaciones antes de dar una interfaz por terminada.
- Mover los textos a `strings.xml` en lugar de escribirlos directamente en los layouts, para facilitar la traducción y el mantenimiento.
- Asignar `id` solo a las vistas que se necesiten referenciar, y con nombres descriptivos (`tvTitulo`, `btnIngresar`).
