
package com.ceej.veyra.composables

import androidx.compose.runtime.Composable

@Composable
fun ModuleAlertDialog(
    title: String,
    message: String,
    onDismissRequest: () -> Unit,
    confirmText: String?,
    status: DialogStatus? = null
) {
    CustomDialogCard(
        title = title,
        message = message,
        confirmText = confirmText,
        onDismissRequest = onDismissRequest,
        status = status
        )
}

// LOGIN DIALOGS
@Composable
fun InvalidCredentialsAlertDialog(
    title: String,
    message: String,
    confirmText: String,
    onDismissRequest: () -> Unit,
    status: DialogStatus
) {
    ModuleAlertDialog(
        title = title,
        message = message,
        confirmText = confirmText,
        onDismissRequest = onDismissRequest,
        status = status
    )
}

@Composable
fun InputEmailAndPasswordDialog(
    title: String,
    message: String,
    confirmText: String,
    onDismissRequest: () -> Unit,
    status: DialogStatus
) {
        ModuleAlertDialog(
            title = title,
            message = message,
            confirmText = confirmText,
            onDismissRequest = onDismissRequest,
            status = status
        )
}

// NETWORK DIALOG
@Composable
fun NetworkAlertDialog(
    title: String,
    message: String,
    onDismissRequest: () -> Unit,
    confirmText: String? = null,
    status: DialogStatus
) {
    ModuleAlertDialog(
        title = title,
        message= message,
        confirmText = confirmText,
        status = status,
        onDismissRequest = onDismissRequest
    )
}

// REGISTRATION DIALOG
@Composable
fun SignUpDialog(
    title: String,
    message: String,
    confirmText: String,
    onDismissRequest: () -> Unit,
    status: DialogStatus
) {
    ModuleAlertDialog(
        title = title,
        message = message,
        confirmText = confirmText,
        onDismissRequest = onDismissRequest,
        status = status

    )
}