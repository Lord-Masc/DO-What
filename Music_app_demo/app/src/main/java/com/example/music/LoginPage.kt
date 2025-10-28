package com.example.music

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.Divider
import androidx.compose.material.Icon
import androidx.compose.material.OutlinedButton
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Login_Signup(){

    var Email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

//     Column (
//         modifier = Modifier.fillMaxSize().background(Color.Transparent).padding(24.dp),
//         horizontalAlignment = Alignment.CenterHorizontally,
//         verticalArrangement = Arrangement.Center,
//
//     ){
//
//         Spacer(modifier = Modifier.padding(top = 10.dp))
          Column(
              modifier = Modifier.clip(RoundedCornerShape(20.dp)).fillMaxWidth().height(460.dp).background(Color.Transparent).padding(20.dp).wrapContentSize()
          ){
              Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.Center
              ) {
                  Text(text="Music", fontSize = 20.sp)
              }
              OutlinedTextField(
                  value = Email,
                  onValueChange = {Email = it},
                  label = { Text("Email") },
                  modifier = Modifier.fillMaxWidth(),
                  leadingIcon = {
                      Icon(imageVector = Icons.Default.Email, contentDescription = null)
                  }
              )
              OutlinedTextField(
                  value = password,
                  onValueChange = {password = it},
                  label = { Text("Password") },
                  visualTransformation = PasswordVisualTransformation(),
                  keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                  modifier = Modifier.fillMaxWidth(),
                  leadingIcon = {
                      Icon(painter = painterResource(R.drawable.baseline_password_24), contentDescription = null)
                  }
              )
              Spacer(modifier = Modifier.padding(top = 10.dp))
              OutlinedButton(onClick = {}, modifier = Modifier.fillMaxWidth().height(36.dp)) {
                  Text(text = "Login")
              }
              Text(text = "Forget password ?" , color = Color.Blue,modifier = Modifier.padding(top = 8.dp).clickable{},)
              Row (
                  verticalAlignment = Alignment.CenterVertically,
                  modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp)
              ){
                  Divider(
                      thickness = 1.dp,
                      color = Color.Black,
                      modifier = Modifier.padding(vertical = 10.dp).weight(1f)
                  )
                  Text(text = "Or", modifier = Modifier.padding(start = 8.dp, end = 8.dp))
                  Divider(
                      thickness = 1.dp,
                      color = Color.Black,
                      modifier = Modifier.padding(vertical = 10.dp).weight(1f)
                  )
              }
              Button(onClick = {
                         // TODO sign in with facebook
              }, modifier = Modifier.fillMaxWidth()) {
                  Text(text = "FaceBook")
              }
              Button(onClick = {

              }, modifier = Modifier.fillMaxWidth(),
                  colors = ButtonDefaults.buttonColors(
                      backgroundColor = Color.White,
                      contentColor = Color.Black
                  )
              ) {
                  Text(text = "Google")
              }
              Divider(
                  color = Color.Black,
                  thickness = 1.dp,
                  modifier = Modifier.padding(vertical = 10.dp)
              )
              Row(modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.Center
              ) {
                  Text(text = "Not a member?", fontSize = 16.sp)
                  Text(text = " SIGN UP",fontSize = 16.sp, fontWeight = FontWeight.Bold, fontStyle = FontStyle.Italic, color = Color.Red, modifier = Modifier.clickable{})
              }
          }
     }
//}
@Preview(showBackground = true)
@Composable
fun Login_SignupPreview(){
    Login_Signup()
}
