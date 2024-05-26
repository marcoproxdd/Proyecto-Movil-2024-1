// main.dart
import 'package:flutter/material.dart';
import '/screens/home_screen.dart';
import '/screens/Login.dart';
import '/screens/Register.dart';
import '/screens/payment.dart';
import 'screens/Recuperar.dart'; // Importa la pantalla que creamos

import 'package:firebase_core/firebase_core.dart';
import 'firebase_options.dart';

void main() async {
  WidgetsFlutterBinding.ensureInitialized();
  await Firebase.initializeApp(
    options: DefaultFirebaseOptions.currentPlatform,
  );
  runApp(MyApp());
}

class MyApp extends StatelessWidget {
  const MyApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      debugShowCheckedModeBanner: false,
      title: 'Milly Pizzeria',
      theme: ThemeData(
        colorScheme: ColorScheme.fromSeed(seedColor: Colors.deepPurple),
        useMaterial3: true,
      ),
      // Cambia MyHomePage por HomeScreen como pantalla principal
      home: SignUpScreen(),
      routes: {
        '/Recuperar.dart': (context) => RecuperarPizza(),
        '/Register.dart': (context) => SignUpScreen(),
        '/Clasicos.dart': (context) => HomeScreen(),
        '/payment.dart': (context) => PaymentScreen(),
        '/Login.dart': (context) => LoginScreen(),
      },
    );
  }
}
