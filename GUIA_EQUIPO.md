# Guía de Trabajo en Equipo - PuntoUni

Este documento define las reglas técnicas y de Git para mantener el código ordenado, evitar conflictos y avanzar en paralelo sin bloquearnos.

---

## 1. Arquitectura y Nivel de Código
El proyecto sigue el patrón **MVVM (Model - View - ViewModel)** con **Jetpack Compose**:
- **`models/`**: Clases de datos (`Punto.kt`).
- **`network/`**: Conexión con servicios externos (`FirestoreService.kt` y `LocationService.kt`).
- **`ui/viewmodel/`**: Lógica de estado (`StateFlow`) que conecta los datos con las pantallas (`PuntoViewModel.kt`).
- **`ui/components/`**: Componentes visuales reutilizables (`PuntoCard.kt`).
- **`ui/screens/`**: Interfaces gráficas en Jetpack Compose (`ListaScreen.kt` y `CrearScreen.kt`).

**Reglas de estilo:**
- Mantener el código claro, legible y acorde a lo visto en clase.
- Evitar librerías de inyección de dependencias complejas (no usar Hilt/Dagger) ni arquitecturas rebuscadas.
- Comentar brevemente los bloques nuevos (permisos de ubicación y consultas a Firestore) para que ambos podamos explicarlos.

---

## 2. División de Responsabilidades y Ramas

⚠️ **REGLA DE ORO:** La rama `main` está protegida. **Nadie hace `git push` directo a `main`.** Todo cambio entra mediante un *Pull Request (PR)* aprobado.

| Integrante | Rama asignada | Archivos permitidos | Tareas principales |
| :--- | :--- | :--- | :--- |
| **Luis Camacho** *(Líder / Backend)* | `refactor/base-puntouni` / `feature/firebase-vm` | `models/Punto.kt`<br>`network/FirestoreService.kt`<br>`ui/viewmodel/PuntoViewModel.kt` | Estructura base, guardar puntos en Firestore y escuchar cambios en tiempo real (`addSnapshotListener`). |
| **Leonardo Rodríguez** *(Colaborador / UI & GPS)* | `feature/gps-y-pantallas` | `network/LocationService.kt`<br>`ui/components/PuntoCard.kt`<br>`ui/screens/ListaScreen.kt`<br>`ui/screens/CrearScreen.kt` | Solicitar permisos de GPS, obtener latitud/longitud, diseñar las pantallas y conectar botón hacia Google Maps. |

*(Nota: No modificar `build.gradle.kts`, `AndroidManifest.xml` ni `MainActivity.kt` sin avisar antes al equipo, ya que son archivos compartidos).*

---

## 3. Flujo de Trabajo en Git (Paso a Paso)

### Al empezar tu tarea:
1. Asegúrate de estar en `main` actualizado:
   ```bash
   git checkout main
   git pull origin main
   ```
2. Crea y muévete a tu rama asignada:
   ```bash
   git checkout -b feature/gps-y-pantallas
   ```

### Mientras programas (Commits):
Haz commits pequeños cada vez que completes una parte funcional. Usa el formato **Conventional Commits** (`tipo: descripción corta en minúsculas`):
- `feat:` cuando agregas una función o pantalla nueva (ej. `feat: agrega tarjeta de punto en lista`).
- `fix:` cuando corriges un error (ej. `fix: valida campos vacios antes de guardar`).
- `docs:` cuando actualizas documentación o comentarios.

Ejemplo:
```bash
git add .
git commit -m "feat: implementa lectura de coordenadas gps"
git push -u origin feature/gps-y-pantallas
```

### Al terminar tu módulo:
1. Ve al repositorio en GitHub y haz clic en **Compare & pull request**.
2. Verifica que la base sea `main` y la comparación sea tu rama.
3. Escribe una breve descripción de lo que hiciste y crea el **Pull Request**.
4. Avisa a tu compañero para que revise el código, lo apruebe y haga el **Merge**.

---

## 4. Criterios de Entrega (Rúbrica)
- [ ] Interfaz funcional y clara en Jetpack Compose (Material 3).
- [ ] Arquitectura MVVM respetada (sin lógica de base de datos dentro de las pantallas).
- [ ] Lectura real de sensor del dispositivo (GPS con latitud y longitud).
- [ ] Persistencia y actualización en tiempo real con Firebase Firestore.
- [ ] Generación y publicación de `.apk` y `.aab` en **GitHub Releases**.