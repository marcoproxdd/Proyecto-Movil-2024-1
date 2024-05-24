// screens/recuperar_pizza.dart
import 'package:flutter/material.dart';

class RecuperarPizza extends StatefulWidget {
  const RecuperarPizza({super.key});

  @override
  // ignore: library_private_types_in_public_api
  _RecuperarPizzaState createState() => _RecuperarPizzaState();
}

class _RecuperarPizzaState extends State<RecuperarPizza> {
  final TextEditingController _emailController = TextEditingController();

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: const Text('Recuperar Pizza'),
      ),
      body: Padding(
        padding: const EdgeInsets.all(16.0),
        child: Column(
          mainAxisAlignment: MainAxisAlignment.center,
          children: <Widget>[
            TextField(
              controller: _emailController,
              keyboardType: TextInputType.emailAddress,
              decoration: const InputDecoration(
                labelText: 'Correo electrónico',
                hintText: 'example@example.com',
              ),
            ),
            SizedBox(height: 16.0),
            ElevatedButton(
              onPressed: () {
                // Aquí va el código para recuperar la cuenta
              },
              child: const Text('Recuperar'),
            ),
          ],
        ),
      ),
    );
  }
}