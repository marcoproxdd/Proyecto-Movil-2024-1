import 'package:flutter/material.dart';
import 'customappBar.dart'; // Asegúrate de importar el nuevo widget

class PizzaScreen extends StatelessWidget {
  const PizzaScreen({super.key});

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: const CustomAppBar(title: 'Tu Pizzeria'), // Usar CustomAppBar
      body: Padding(
        padding: const EdgeInsets.all(16.0),
        child: Center(
          child: Column(
            mainAxisAlignment: MainAxisAlignment.center,
            children: [
              const Text(
                '¡Que gusto tenerte aquí!',
                style: TextStyle(
                  fontSize: 24,
                  fontWeight: FontWeight.bold,
                ),
              ),
              const SizedBox(height: 40),
              ElevatedButton(
                onPressed: () {
                  // Acción cuando se presiona el botón Pizza Fiesta
                },
                child: const Text('Pizza Fiesta'),
                style: ElevatedButton.styleFrom(
                  backgroundColor: const Color.fromARGB(255, 233, 132, 208),
                ),
              ),
              const SizedBox(height: 40),
              ElevatedButton(
                onPressed: () {
                  // Acción cuando se presiona el botón Hawaiian Pizza
                },
                child: const Text('Hawaiian Pizza'),
                style: ElevatedButton.styleFrom(
                  backgroundColor: const Color.fromARGB(255, 230, 233, 83),
                ),
              ),
              const SizedBox(height: 40),
              ElevatedButton(
                onPressed: () {
                  // Acción cuando se presiona el botón Bebidas
                },
                child: const Text('Bebidas'),
                style: ElevatedButton.styleFrom(
                  backgroundColor: const Color.fromARGB(255, 125, 219, 172),
                ),
              ),
              const SizedBox(height: 40),
              ElevatedButton(
                onPressed: () {
                  // Acción cuando se presiona el botón The Works
                },
                child: const Text('The Works'),
                style: ElevatedButton.styleFrom(
                  backgroundColor: const Color.fromARGB(255, 92, 201, 77),
                ),
              ),
            ],
          ),
        ),
      ),
    );
  }
}
