import 'package:flutter/material.dart';
import 'package:provider/provider.dart';
import 'screens/home_screen.dart';
import 'screens/login.dart';
import 'screens/register.dart';
import 'screens/payment.dart';
import 'screens/recuperar.dart';
import 'screens/settings_screen.dart';
import 'settings_model.dart';
import 'package:firebase_core/firebase_core.dart';
import 'firebase_options.dart';

void main() async {
  WidgetsFlutterBinding.ensureInitialized();
  await Firebase.initializeApp(
    options: DefaultFirebaseOptions.currentPlatform,
  );
  runApp(
    ChangeNotifierProvider(
      create: (context) => SettingsModel(),
      child: const MyApp(),
    ),
  );
}

class MyApp extends StatelessWidget {
  const MyApp({super.key});

  @override
  Widget build(BuildContext context) {
    return Consumer<SettingsModel>(
      builder: (context, settings, child) {
        final brightness =
            settings.isDarkMode ? Brightness.dark : Brightness.light;

        return MaterialApp(
          debugShowCheckedModeBanner: false,
          title: 'Milly Pizzeria',
          theme: ThemeData(
            colorScheme: ColorScheme.fromSeed(
              seedColor: Colors.deepPurple,
              brightness: brightness,
            ),
            useMaterial3: true,
          ),
          home: const LoginScreen(),
          routes: {
            '/Recuperar': (context) => const RecuperarPizza(),
            '/Register': (context) => const SignUpScreen(),
            '/Clasicos': (context) => HomeScreen(),
            '/payment': (context) => const PaymentScreen(),
            '/Login': (context) => const LoginScreen(),
            '/Settings': (context) => const SettingsScreen(),
          },
        );
      },
    );
  }
}
