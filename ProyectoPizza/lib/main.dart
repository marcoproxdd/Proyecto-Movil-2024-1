import 'package:flutter/material.dart';
import 'package:provider/provider.dart';
import 'screens/variados.dart';
import 'screens/login.dart';
import 'screens/register.dart';
import 'screens/recuperar.dart';
import 'screens/settings_screen.dart';
import 'settings_model.dart';

void main() {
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
          title: 'Flutter Demo',
          debugShowCheckedModeBanner: false, // Ocultar el banner de depuración
          theme: ThemeData(
            colorScheme: ColorScheme.fromSeed(
              seedColor: Colors.deepPurple,
              brightness: brightness,
            ),
            useMaterial3: true,
            brightness:
                brightness, // Asegúrate de que esto coincida con el ColorScheme
          ),
          home: const LoginScreen(),
          routes: {
            '/Recuperar': (context) => const RecuperarPizza(),
            '/Register': (context) => const RegisterScreen(),
            '/Variados': (context) => const PizzaScreen(),
            '/Settings': (context) => const SettingsScreen(),
          },
        );
      },
    );
  }
}
