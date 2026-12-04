
package com.ceej.expensetracker.composables

import androidx.compose.material.AlertDialog
import androidx.compose.material.Button
import androidx.compose.material.Text
import androidx.compose.runtime.Composable

@Composable
fun ModuleAlertDialog(
    title: String,
    message: String,
    onDismissRequest: () -> Unit,
    confirmText: String?
) {
    AlertDialog(
        title = {
            Text(text = title)
        },
        text = {
            Text(text = message)
        },
        confirmButton = {
            if (confirmText != null) {
                Button(onClick = onDismissRequest) {
                    Text(confirmText)
                }
            }
        },
        onDismissRequest = onDismissRequest,

        )
}

// LOGIN DIALOGS
@Composable
fun WrongEmailAlertDialog(
    title: String,
    message: String,
    confirmText: String,
    onDismissRequest: () -> Unit) {
    ModuleAlertDialog(
        title = title,
        message = message,
        confirmText = confirmText,
        onDismissRequest = onDismissRequest
    )
}

@Composable
fun WrongPasswordAlertDialog(
    title: String,
    message: String,
    confirmText: String,
    onDismissRequest: () -> Unit) {
    ModuleAlertDialog(
        title = title,
        message = message,
        confirmText = confirmText,
        onDismissRequest = onDismissRequest
    )
}

@Composable
fun InputEmailAndPasswordDialog(
    title: String,
    message: String,
    confirmText: String,
    onDismissRequest: () -> Unit) {
        ModuleAlertDialog(
            title = title,
            message = message,
            confirmText = confirmText,
            onDismissRequest = onDismissRequest
        )
}

// NETWORK DIALOG
@Composable
fun NetworkAlertDialog(
    title: String,
    message: String,
    onDismissRequest: () -> Unit) {
    ModuleAlertDialog(
        title = title,
        message= message,
        confirmText = null,
        onDismissRequest = onDismissRequest
    )
}

// REGISTRATION DIALOG
@Composable
fun SignUpDialog(
    title: String,
    message: String,
    confirmText: String,
    onDismissRequest: () -> Unit
) {
    ModuleAlertDialog(
        title = title,
        message = message,
        confirmText = confirmText,
        onDismissRequest = onDismissRequest
    )
}