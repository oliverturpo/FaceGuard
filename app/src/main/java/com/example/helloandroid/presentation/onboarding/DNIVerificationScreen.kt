package com.example.helloandroid.presentation.onboarding

import androidx.compose.animation.core.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

enum class DNIVerificationStep {
    INPUT_DNI,
    INPUT_PIN,
    SCANNING,
    SUCCESS
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DNIVerificationScreen(
    onVerificationComplete: () -> Unit,
    onBack: () -> Unit
) {
    var currentStep by remember { mutableStateOf(DNIVerificationStep.INPUT_DNI) }
    var dniNumber by remember { mutableStateOf("") }
    var pin by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Verificación de identidad") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            when (currentStep) {
                DNIVerificationStep.INPUT_DNI -> {
                    DNIInputContent(
                        dniNumber = dniNumber,
                        onDNIChange = {
                            if (it.length <= 8) {
                                dniNumber = it
                                error = null
                            }
                        },
                        error = error,
                        onContinue = {
                            if (dniNumber.length == 8) {
                                currentStep = DNIVerificationStep.INPUT_PIN
                            } else {
                                error = "El DNI debe tener 8 dígitos"
                            }
                        }
                    )
                }
                DNIVerificationStep.INPUT_PIN -> {
                    PINInputContent(
                        pin = pin,
                        onPINChange = {
                            if (it.length <= 6) {
                                pin = it
                                error = null
                            }
                        },
                        error = error,
                        onContinue = {
                            if (pin.length == 6) {
                                currentStep = DNIVerificationStep.SCANNING
                            } else {
                                error = "El PIN debe tener 6 dígitos"
                            }
                        },
                        onBack = {
                            currentStep = DNIVerificationStep.INPUT_DNI
                        }
                    )
                }
                DNIVerificationStep.SCANNING -> {
                    ScanningContent(
                        onSuccess = {
                            currentStep = DNIVerificationStep.SUCCESS
                        }
                    )
                }
                DNIVerificationStep.SUCCESS -> {
                    LaunchedEffect(Unit) {
                        kotlinx.coroutines.delay(2000)
                        onVerificationComplete()
                    }
                    SuccessContent()
                }
            }
        }
    }
}

@Composable
private fun DNIInputContent(
    dniNumber: String,
    onDNIChange: (String) -> Unit,
    error: String?,
    onContinue: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(24.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        Spacer(modifier = Modifier.height(32.dp))

        Icon(
            imageVector = Icons.Default.Badge,
            contentDescription = null,
            modifier = Modifier.size(80.dp),
            tint = MaterialTheme.colorScheme.primary
        )

        Text(
            text = "Ingresa tu DNI",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "Necesitamos verificar tu identidad con tu DNI electrónico 3.0",
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 32.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = dniNumber,
            onValueChange = onDNIChange,
            label = { Text("Número de DNI") },
            placeholder = { Text("12345678") },
            leadingIcon = {
                Icon(Icons.Default.Badge, contentDescription = null)
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            isError = error != null,
            supportingText = if (error != null) {
                { Text(error, color = MaterialTheme.colorScheme.error) }
            } else {
                { Text("8 dígitos") }
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = onContinue,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            enabled = dniNumber.length == 8
        ) {
            Text(
                text = "CONTINUAR",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
private fun PINInputContent(
    pin: String,
    onPINChange: (String) -> Unit,
    error: String?,
    onContinue: () -> Unit,
    onBack: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(24.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        Spacer(modifier = Modifier.height(32.dp))

        Icon(
            imageVector = Icons.Default.Lock,
            contentDescription = null,
            modifier = Modifier.size(80.dp),
            tint = MaterialTheme.colorScheme.primary
        )

        Text(
            text = "Ingresa tu PIN",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "Es el PIN de 6 dígitos de tu DNI electrónico",
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = pin,
            onValueChange = onPINChange,
            label = { Text("PIN del DNI") },
            placeholder = { Text("123456") },
            leadingIcon = {
                Icon(Icons.Default.Lock, contentDescription = null)
            },
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
            singleLine = true,
            isError = error != null,
            supportingText = if (error != null) {
                { Text(error, color = MaterialTheme.colorScheme.error) }
            } else {
                { Text("6 dígitos") }
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = onContinue,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            enabled = pin.length == 6
        ) {
            Text(
                text = "ESCANEAR DNI",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }

        OutlinedButton(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("ATRÁS")
        }
    }
}

@Composable
private fun ScanningContent(
    onSuccess: () -> Unit
) {
    val infiniteTransition = rememberInfiniteTransition(label = "nfc")
    val scale by infiniteTransition.animateFloat(
        initialValue = 0.8f,
        targetValue = 1.2f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "scale"
    )

    // Simular escaneo exitoso después de 3 segundos
    LaunchedEffect(Unit) {
        kotlinx.coroutines.delay(3000)
        onSuccess()
    }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier.fillMaxSize()
    ) {
        Box(
            modifier = Modifier
                .size(200.dp)
                .scale(scale),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Nfc,
                contentDescription = "NFC",
                modifier = Modifier.size(120.dp),
                tint = MaterialTheme.colorScheme.primary
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "Esperando DNI...",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Por favor acerque su DNI 3.0 al celular",
            fontSize = 16.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 32.dp)
        )

        Spacer(modifier = Modifier.height(32.dp))

        CircularProgressIndicator()
    }
}

@Composable
private fun SuccessContent() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier.fillMaxSize()
    ) {
        Icon(
            imageVector = Icons.Default.CheckCircle,
            contentDescription = "Éxito",
            modifier = Modifier.size(120.dp),
            tint = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "¡DNI verificado!",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Identidad confirmada",
            fontSize = 16.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
