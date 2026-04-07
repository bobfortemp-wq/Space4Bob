package com.bob.space4bob.ui.screens.login

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import androidx.navigation.NavController
import com.bob.space4bob.ui.navigation.Screen
import com.bob.space4bob.ui.theme.SpaceCard
import com.bob.space4bob.ui.theme.SpaceDivider
import com.bob.space4bob.ui.theme.SpaceField
import com.bob.space4bob.ui.theme.SpaceFieldHint
import com.bob.space4bob.ui.theme.SpacePrimaryDark
import com.bob.space4bob.ui.theme.SpacePrimaryLight
import com.bob.space4bob.ui.theme.SpaceTextPrimary
import com.bob.space4bob.ui.theme.SpaceTextSecondary

@Composable
fun LoginScreen(navController: NavController) {

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var showPassword by remember { mutableStateOf(false) }

    // subtle vignette-like background
    val vignette = Brush.radialGradient(
        colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.35f)),
        radius = 1200f
    )

    Scaffold {
        ConstraintLayout(
            modifier = Modifier
                .padding(it)
                .fillMaxSize()
                .background(SpaceCard)
        ) {
            val (lock, title, subtitle, card, footerTitleRow, footerText) = createRefs()

            // Lock badge
            Surface(
                modifier = Modifier
                    .size(62.dp)
                    .constrainAs(lock) {
                        top.linkTo(parent.top, 48.dp)
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                    },
                color = Color(0xFF171A21),
                shape = RoundedCornerShape(31.dp),
                tonalElevation = 0.dp,
                shadowElevation = 0.dp
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Default.Lock,
                        contentDescription = null,
                        tint = SpacePrimaryLight,
                        modifier = Modifier.size(26.dp)
                    )
                }
            }

            Text(
                text = "Space4Bob",
                color = SpaceTextPrimary,
                fontSize = 36.sp,
                fontWeight = FontWeight.ExtraBold,
                modifier = Modifier.constrainAs(title) {
                    top.linkTo(lock.bottom, 16.dp)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                }
            )

            Text(
                text = "Enter your personal sanctuary",
                color = SpaceTextSecondary,
                fontSize = 14.sp,
                modifier = Modifier.constrainAs(subtitle) {
                    top.linkTo(title.bottom, 6.dp)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                }
            )

            // Main card
            Surface(
                modifier = Modifier
                    .constrainAs(card) {
                        top.linkTo(subtitle.bottom, 28.dp)
                        start.linkTo(parent.start, 16.dp)
                        end.linkTo(parent.end, 16.dp)
                        width = Dimension.fillToConstraints
                    },
                color = SpaceCard,
                shape = RoundedCornerShape(28.dp),
                tonalElevation = 5.dp,
                shadowElevation = 5.dp,
                border = ButtonDefaults.outlinedButtonBorder.copy(
                    width = 2.dp,
                    brush = Brush.linearGradient(listOf(Color.White.copy(0.06f), Color.Transparent))
                )
            ) {
                ConstraintLayout(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 22.dp)
                ) {
                    val (
                        welcome, createAccount,
                        emailLabel, emailField,
                        passRowLabel, forgot,
                        passField,
                        unlock,
                        dividerRow,
                        socialRow
                    ) = createRefs()

                    Text(
                        text = "Welcome back",
                        color = SpaceTextPrimary,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.constrainAs(welcome) {
                            top.linkTo(parent.top)
                            start.linkTo(parent.start,10.dp)
                        }
                    )

                    Text(
                        text = "CREATE ACCOUNT",
                        color = SpacePrimaryLight,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier
                            .clickable { navController.navigate(Screen.Signup.route) }
                            .constrainAs(createAccount) {
                                bottom.linkTo(emailLabel.bottom)
//                                baseline.linkTo(welcome.baseline)
                                end.linkTo(parent.end,10.dp)
                            }
                    )

                    Text(
                        text = "EMAIL ADDRESS",
                        color = SpaceTextSecondary,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
//                        letterSpacing = 1.2.sp,
                        modifier = Modifier.constrainAs(emailLabel) {
                            top.linkTo(welcome.bottom, 26.dp)
                            start.linkTo(parent.start, 10.dp)
                        }
                    )

                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        placeholder = { Text("name@domain.com", color = SpaceFieldHint) },
                        modifier = Modifier
//                            .height(56.dp)
                            .constrainAs(emailField) {
                                top.linkTo(emailLabel.bottom, 10.dp)
                                start.linkTo(parent.start)
                                end.linkTo(parent.end)
                                width = Dimension.fillToConstraints
                            },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                        shape = RoundedCornerShape(28.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = SpaceField,
                            unfocusedContainerColor = SpaceField,
                            focusedBorderColor = Color.Transparent,
                            unfocusedBorderColor = Color.Transparent,
                            cursorColor = SpacePrimaryLight,
                            focusedTextColor = SpaceTextPrimary,
                            unfocusedTextColor = SpaceTextPrimary
                        )
                    )

                    Text(
                        text = "SECURITY KEY",
                        color = SpaceTextSecondary,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
//                        letterSpacing = 1.2.sp,
                        modifier = Modifier.constrainAs(passRowLabel) {
                            top.linkTo(emailField.bottom, 20.dp)
                            start.linkTo(parent.start, 10.dp)
                        }
                    )

                    Text(
                        text = "FORGOT?",
                        color = SpaceTextSecondary,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier
                            .clickable { navController.navigate(Screen.Forgot.route) }
                            .constrainAs(forgot) {
                                baseline.linkTo(passRowLabel.baseline)
                                end.linkTo(parent.end, 10.dp)
                            }
                    )

                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        placeholder = { Text("••••••••", color = SpaceFieldHint) },
                        modifier = Modifier
//                            .height(56.dp)
                            .constrainAs(passField) {
                                top.linkTo(passRowLabel.bottom, 10.dp)
                                start.linkTo(parent.start)
                                end.linkTo(parent.end)
                                width = Dimension.fillToConstraints
                            },
                        singleLine = true,
                        visualTransformation = if (showPassword) VisualTransformation.None else PasswordVisualTransformation(),
                        trailingIcon = {
                            IconButton(onClick = { showPassword = !showPassword }) {
                                Icon(
                                    imageVector = if (showPassword) Icons.Filled.Close else Icons.Filled.Check,
                                    contentDescription = null,
                                    tint = SpaceTextSecondary
                                )
                            }
                        },
                        shape = RoundedCornerShape(28.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = SpaceField,
                            unfocusedContainerColor = SpaceField,
                            focusedBorderColor = Color.Transparent,
                            unfocusedBorderColor = Color.Transparent,
                            cursorColor = SpacePrimaryLight,
                            focusedTextColor = SpaceTextPrimary,
                            unfocusedTextColor = SpaceTextPrimary
                        ),
                    )

                    // Gradient button (ConstraintLayout-friendly)
                    Box(
                        modifier = Modifier
                            .height(46.dp)
                            .clip(RoundedCornerShape(30.dp))
                            .background(
                                Brush.horizontalGradient(
                                    listOf(SpacePrimaryLight, SpacePrimaryDark)
                                )
                            )
                            .clickable { /*onUnlock()*/ }
                            .constrainAs(unlock) {
                                top.linkTo(passField.bottom, 22.dp)
                                start.linkTo(parent.start)
                                end.linkTo(parent.end)
                                width = Dimension.fillToConstraints
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "UNLOCK VAULT",
                                color = Color(0xFF0B1020),
                                fontWeight = FontWeight.Bold,
//                                letterSpacing = 1.3.sp
                            )
                            Spacer(Modifier.width(10.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = null,
                                tint = Color(0xFF0B1020)
                            )
                        }
                    }

                    // Divider "OR CONTINUE WITH"
                    Row(
                        modifier = Modifier.constrainAs(dividerRow) {
                            top.linkTo(unlock.bottom, 22.dp)
                            start.linkTo(parent.start)
                            end.linkTo(parent.end)
                            width = Dimension.fillToConstraints
                        },
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        HorizontalDivider(
                            Modifier.weight(1f),
                            thickness = 1.dp,
                            color = SpaceDivider
                        )
                        Text(
                            text = "  OR CONTINUE WITH  ",
                            color = SpaceTextSecondary,
                            fontSize = 11.sp,
                            letterSpacing = 1.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                        HorizontalDivider(
                            Modifier.weight(1f),
                            thickness = 1.dp,
                            color = SpaceDivider
                        )
                    }

                    // Social buttons row
                    Row(
                        modifier = Modifier.constrainAs(socialRow) {
                            top.linkTo(dividerRow.bottom, 18.dp)
                            start.linkTo(parent.start)
                            end.linkTo(parent.end)
                            width = Dimension.fillToConstraints
                        },
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        SocialPillButton(
                            modifier = Modifier.weight(1f),
                            label = "Google",
                            onClick = { /*onGoogle*/ }
                        )
                        SocialPillButton(
                            modifier = Modifier.weight(1f),
                            label = "Apple ID",
                            leading = {
                                Text(
                                    "iOS",
                                    color = SpaceTextSecondary,
                                    fontWeight = FontWeight.Bold
                                )
                            },
                            onClick = { /*onApple*/ }
                        )
                    }
                }
            }

            // Footer links
            Row(
                modifier = Modifier.constrainAs(footerTitleRow) {
                    top.linkTo(card.bottom, 28.dp)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                },
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Text(
                    "PRIVACY POLICY", color = SpaceTextSecondary, fontSize = 12.sp,
//                    letterSpacing = 2.sp
                )
                Text("•", color = SpaceTextSecondary, fontSize = 12.sp)
                Text(
                    "TERMS OF USE", color = SpaceTextSecondary, fontSize = 12.sp,
//                    letterSpacing = 2.sp
                )
            }

            Text(
                text = "Encrypted with AES-256 for your ultimate peace of mind.\nAll data remains local unless synced.",
                textAlign = TextAlign.Center,
                color = SpaceTextSecondary.copy(alpha = 0.55f),
                fontSize = 11.sp,
                lineHeight = 16.sp,
                modifier = Modifier.constrainAs(footerText) {
                    top.linkTo(footerTitleRow.bottom, 10.dp)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                    bottom.linkTo(parent.bottom, 18.dp)
                }
            )
        }
    }
}

@Composable
private fun SocialPillButton(
    modifier: Modifier = Modifier,
    label: String,
    leading: @Composable (() -> Unit)? = null,
    onClick: () -> Unit
) {
    Surface(
        modifier = modifier
            .height(46.dp)
            .clip(RoundedCornerShape(26.dp))
            .clickable { onClick() },
        color = Color(0xFF1A1D23),
        tonalElevation = 0.dp,
        shadowElevation = 0.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            if (leading != null) {
                leading()
                Spacer(Modifier.width(10.dp))
            } else {
                // simple placeholder square (replace with your Google icon)
                Box(
                    Modifier
                        .size(18.dp)
                        .background(Color.White.copy(alpha = 0.85f), RoundedCornerShape(4.dp))
                )
                Spacer(Modifier.width(10.dp))
            }

            Text(label, color = SpaceTextPrimary, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun LoginPreview() {
    LoginScreen(navController = NavController(context = LocalContext.current))
}
