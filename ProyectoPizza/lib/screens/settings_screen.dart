import 'package:flutter/material.dart';
import 'package:provider/provider.dart';
import '../settings_model.dart';  // Asegúrate de importar el modelo correctamente

class SettingsScreen extends StatelessWidget {
  const SettingsScreen({super.key});

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: const Text('Configuración'),
      ),
      body: Padding(
        padding: const EdgeInsets.all(16.0),
        child: Column(
          crossAxisAlignment: CrossAxisAlignment.start,
          children: <Widget>[
            Consumer<SettingsModel>(
              builder: (context, settings, child) {
                return SwitchListTile(
                  title: const Text('Modo Oscuro'),
                  value: settings.isDarkMode,
                  onChanged: (bool value) {
                    settings.toggleDarkMode();
                  },
                );
              },
            ),
            Consumer<SettingsModel>(
              builder: (context, settings, child) {
                return SwitchListTile(
                  title: const Text('Habilitar Notificaciones'),
                  value: settings.notificationsEnabled,
                  onChanged: (bool value) {
                    settings.toggleNotificationsEnabled();
                  },
                );
              },
            ),
          ],
        ),
      ),
    );
  }
}
