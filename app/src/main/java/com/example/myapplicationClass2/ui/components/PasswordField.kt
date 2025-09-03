

package com.example.myapplicationClass2.ui.components
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.myapplicationClass2.ui.theme.AppColors

@Composable
fun PasswordField(
    label: String,
    value: String,
    onChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    filledLight: Boolean = true
) {
    OutlinedTextField(
        value = value,
        onValueChange = onChange,
        label = { Text(label) },
        singleLine = true,
        visualTransformation = PasswordVisualTransformation(),
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = if (filledLight)
            OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color.Transparent,
                unfocusedBorderColor = Color.Transparent,
                unfocusedContainerColor = AppColors.FieldBg
            )
        else
            OutlinedTextFieldDefaults.colors(
                focusedBorderColor = AppColors.BrandBlue,
                unfocusedBorderColor = AppColors.BrandBlue
            )
    )
}
