import 'package:flutter/material.dart';
import 'customappBar.dart'; // Asegúrate de importar el nuevo widget

class RecuperarPizza extends StatefulWidget {
  const RecuperarPizza({super.key});

  @override
  _RecuperarPizzaState createState() => _RecuperarPizzaState();
}

class _RecuperarPizzaState extends State<RecuperarPizza> {
  final TextEditingController _emailController = TextEditingController();
  final _formKey = GlobalKey<FormState>();

  String? _validateEmail(String? value) {
    if (value == null || value.isEmpty) {
      return 'Por favor ingrese su correo electrónico';
    }
    final emailRegex = RegExp(r'^[^@]+@[^@]+\.[^@]+');
    if (!emailRegex.hasMatch(value)) {
      return 'Por favor ingrese un correo electrónico válido';
    }
    return null;
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: const CustomAppBar(title: 'Recuperar Pizza'), // Usar CustomAppBar
      body: Padding(
        padding: const EdgeInsets.all(16.0),
        child: Form(
          key: _formKey,
          child: Column(
            mainAxisAlignment: MainAxisAlignment.center,
            children: <Widget>[
              TextFormField(
                controller: _emailController,
                keyboardType: TextInputType.emailAddress,
                decoration: const InputDecoration(
                  labelText: 'Correo electrónico',
                  hintText: 'example@example.com',
                ),
                validator: _validateEmail,
              ),
              const SizedBox(height: 16.0),
              ElevatedButton(
                onPressed: () {
                  if (_formKey.currentState!.validate()) {
                    // Aquí va el código para recuperar la cuenta
                  }
                },
                child: const Text('Recuperar'),
              ),
            ],
          ),
        ),
      ),
    );
  }
}
