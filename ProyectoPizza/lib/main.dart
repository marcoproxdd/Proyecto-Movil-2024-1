import 'package:flutter/material.dart';
import 'package:firebase_core/firebase_core.dart'; // Importa Firebase Core
import 'package:provider/provider.dart';
import 'package:proyecto_pizza/firebase_options.dart';
import 'package:proyecto_pizza/screens/Register.dart';
import 'screens/variados.dart';
import 'screens/Login.dart';
import 'screens/Register.dart';
import 'screens/recuperar.dart';
import 'screens/settings_screen.dart';
import 'settings_model.dart';
import 'screens/auth_provider.dart'; // Agrega la importación de AuthProvider

void main() async {
  // Asegúrate de inicializar Firebase antes de que se ejecute runApp
  WidgetsFlutterBinding.ensureInitialized();
  await Firebase.initializeApp(
    options: DefaultFirebaseOptions.currentPlatform,
  );

  runApp(
    MultiProvider(
      providers: [
        ChangeNotifierProvider(create: (_) => SettingsModel()),
        ChangeNotifierProvider(
            create: (_) => AuthProvider()), // Agrega AuthProvider aquí
      ],
      child: const MyApp(),
    ),
  );
}

class MyApp extends StatelessWidget {
  const MyApp({Key? key}) : super(key: key);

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
            colorScheme: ColorScheme.fromSwatch(
              primarySwatch: Colors.deepPurple, // Cambiado a fromSwatch
              brightness: brightness,
            ),
            useMaterial3: true,
            brightness:
                brightness, // Asegúrate de que esto coincida con el ColorScheme
          ),
          home: SignUpScreen(),
          routes: {
            '/Recuperar.dart': (context) => RecuperarPizza(),
            '/Register.dart': (context) => SignUpScreen(),
            '/Variados.dart': (context) => PizzaScreen(),
            '/Login.dart': (context) => LoginScreen(),
            '/Settings.dart': (context) => const SettingsScreen(),
          },
        );
      },
    );
  }
}
