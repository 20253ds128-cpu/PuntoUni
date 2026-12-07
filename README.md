# PuntoUni 📍

Aplicación móvil nativa para Android desarrollada en **Kotlin** y **Jetpack Compose** bajo el patrón arquitectónico **MVVM**. Funciona como un directorio colaborativo donde los estudiantes comparten y descubren lugares útiles en tiempo real (zonas con Wi-Fi, enchufes disponibles, mesas de estudio o comida económica) con geolocalización exacta.

## Tecnologías utilizadas
- **Lenguaje:** Kotlin
- **Interfaz de usuario:** Jetpack Compose (Material 3)
- **Arquitectura:** MVVM (`ViewModel` + `StateFlow`)
- **Consumo de API REST:** Retrofit + Gson
- **Sensor:** GPS (`FusedLocationProviderClient`)
- **Base de datos relacional:** PostgreSQL (Supabase)

## Configuración local (Credenciales)
Para ejecutar el proyecto localmente, agrega tus credenciales de Supabase al final del archivo `local.properties` en la raíz del proyecto:

    SUPABASE_URL=https://tu-proyecto.supabase.co/
    SUPABASE_KEY=tu-llave-anon-public

## Integrantes
- **Luis Camacho** - *Arquitectura, Base de Datos (PostgreSQL/Supabase), Retrofit y ViewModel*
- **Leonardo Rodríguez** - *Interfaces en Compose, Componentes y Geolocalización (GPS)*

## Descarga
Los archivos instalables (`.apk` y `.aab`) se encuentran disponibles en la sección de **Releases** de este repositorio.