# FaceGuard - Sistema de Verificación Biométrica para Starlink

## Problema
Cuando roban un celular, el ladrón puede recuperar cuentas usando "Olvidé mi contraseña" + SMS porque:
- Tiene acceso al email (Gmail ya logueado)
- Recibe códigos SMS en el mismo teléfono
- Puede activar servicios y hacer compras fraudulentas

## Solución
Sistema de verificación biométrica en dos niveles:
1. **NFC + PIN del DNI** → Operaciones críticas
2. **Reconocimiento Facial** → Recuperación de cuenta

---

## Arquitectura del Sistema

### Registro Inicial (Una vez)
```
1. Crear cuenta (email + contraseña)
2. Escanear DNI con NFC + PIN de 6 dígitos
3. Capturar rostro (3-5 fotos)
4. Guardar datos encriptados localmente
```

### Niveles de Seguridad

| Operación | Verificación |
|-----------|--------------|
| Login normal, ver stats | Email + contraseña |
| Activar plan, cambiar pago, compras > $100 | **NFC + PIN del DNI** |
| Olvidé contraseña, nuevo dispositivo | **Reconocimiento facial** |

---

## Flujo Técnico

### 1. Operaciones Críticas (NFC)
```
Usuario intenta activar servicio
  ↓
App pide: PIN de 6 dígitos + acercar DNI
  ↓
Lee chip NFC (ICAO 9303)
  ↓
Valida PIN y datos del DNI
  ↓
✅ Operación permitida / ❌ Bloqueada
```

**¿Por qué es seguro?**
- Ladrón no tiene DNI físico de la víctima
- Chip no se puede clonar (tecnología EAL5+)
- No conoce el PIN de 6 dígitos

### 2. Recuperación de Cuenta (Facial)
```
Usuario hace "Olvidé mi contraseña"
  ↓
App activa cámara frontal
  ↓
Captura rostro + liveness detection (parpadeo)
  ↓
Compara con template guardado (TensorFlow Lite)
  ↓
✅ Cosine similarity > 0.90 → Acceso permitido
❌ < 0.85 → Cuenta bloqueada + alerta al email
```

**¿Por qué es seguro?**
- Ladrón no puede suplantar el rostro de la víctima
- Liveness detection previene fotos/videos
- Template facial guardado localmente (encriptado)

---

## Stack Tecnológico

### Backend/Local
- **NFC:** JMRTD (lectura DNI electrónico ICAO 9303)
- **Facial:** ML Kit (detección) + TensorFlow Lite (reconocimiento)
- **Storage:** Room Database + EncryptedSharedPreferences
- **Crypto:** AES-256 para datos sensibles

### Frontend
- **Kotlin** + **Jetpack Compose**
- **CameraX** para captura facial
- **Hilt** para inyección de dependencias
- **Navigation Compose**

### Arquitectura
- **Clean Architecture** (data / domain / presentation)
- **MVVM** con ViewModels
- **Coroutines** para operaciones async

---

## Estructura del Proyecto

```
app/
├── data/
│   ├── local/
│   │   ├── database/          # Room DB
│   │   └── security/          # Encriptación
│   ├── nfc/
│   │   ├── DNIReader.kt       # Lector NFC
│   │   └── PINValidator.kt
│   └── face/
│       ├── FaceDetector.kt    # ML Kit
│       └── FaceRecognizer.kt  # TensorFlow Lite
│
├── domain/
│   ├── model/
│   │   ├── User.kt
│   │   ├── DNIData.kt
│   │   └── SecurityLevel.kt   # NORMAL, CRITICAL, RECOVERY
│   └── usecase/
│       ├── RegisterUserUseCase.kt
│       ├── VerifyNFCUseCase.kt
│       └── VerifyFaceUseCase.kt
│
└── presentation/
    ├── registration/          # Registro inicial
    ├── verification/          # Verificaciones NFC/Facial
    └── home/                  # App principal
```

---

## Plan de Implementación

### Fase 1: Base (Días 1-2)
- [ ] Limpiar proyecto
- [ ] Configurar dependencias (JMRTD, TensorFlow Lite)
- [ ] Crear modelos de dominio
- [ ] Setup Room Database

### Fase 2: NFC (Días 3-4)
- [ ] Implementar lector NFC con JMRTD
- [ ] Validación de PIN
- [ ] UI de escaneo DNI
- [ ] Guardar datos encriptados

### Fase 3: Facial (Días 5-6)
- [ ] Integrar ML Kit para detección
- [ ] Implementar TensorFlow Lite para reconocimiento
- [ ] Liveness detection (parpadeo)
- [ ] Guardar template facial

### Fase 4: Integración (Días 7-8)
- [ ] SecurityManager (determinar nivel de seguridad)
- [ ] Flujos completos de verificación
- [ ] Navegación entre pantallas

### Fase 5: Testing (Días 9-10)
- [ ] Pruebas con DNI real
- [ ] Ajuste de umbrales de similitud facial
- [ ] Casos de error y edge cases

### Fase 6: Hackathon (Día 11)
- [ ] Demo funcional
- [ ] Presentación
- [ ] Video pitch

---

## Ventajas Competitivas

### Seguridad
- ✅ Bloquea fraude por robo de celular
- ✅ No depende de SMS/Email (vulnerables)
- ✅ DNI oficial del gobierno (no falsificable)

### UX
- ✅ Registro de 5 minutos (una vez)
- ✅ Uso diario sin fricciones
- ✅ Seguridad extra solo cuando importa

### Escalabilidad
- ✅ 30M de peruanos con DNI 3.0
- ✅ Procesamiento on-device (sin servidores costosos)
- ✅ Open-source (TensorFlow Lite, ML Kit)

### Costos
- ✅ $0.01 por verificación vs $0.50 de FaceTec
- ✅ No requiere infraestructura cloud costosa

---

## Requisitos Técnicos

### Dispositivo
- Android 10+ (API 30+)
- NFC habilitado
- Cámara frontal

### Permisos
```xml
<uses-permission android:name="android.permission.NFC" />
<uses-permission android:name="android.permission.CAMERA" />
```

### DNI
- DNI electrónico 3.0 de Perú
- PIN de 6 dígitos (proporcionado por RENIEC)

---

## Notas de Seguridad

1. **Datos biométricos:** Se guardan solo localmente, encriptados con AES-256
2. **PIN del DNI:** Se hashea antes de guardar (nunca en texto plano)
3. **Templates faciales:** Embeddings de 512 números (no imágenes)
4. **GDPR-friendly:** Usuario da consentimiento explícito

---

## Contacto

**Hackathon:** 14 de Noviembre, 2025
**Proyecto:** FaceGuard - Verificación Biométrica Anti-Fraude
