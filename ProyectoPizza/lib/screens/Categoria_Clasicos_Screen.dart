import 'package:flutter/material.dart';
import '/models/Orden.dart';

class CategoriaClasicosScreen extends StatelessWidget {
  final List<Orden> clasicos;

  const CategoriaClasicosScreen({Key? key, required this.clasicos})
      : super(key: key);

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: Text('Clásicos'),
      ),
      body: ListView.builder(
        itemCount: clasicos.length,
        itemBuilder: (context, index) {
          final Orden = clasicos[index];
          return ListTile(
            title: Text(Orden.nombre),
            subtitle: Column(
              crossAxisAlignment: CrossAxisAlignment.start,
              children: [
                Text('Precio: \$${Orden.precio.toString()}'),
                Text('Descripción: ${Orden.descripcion}'),
              ],
            ),
            leading: Image.asset(
              Orden.imagen,
              height: 50,
              width: 50,
              fit: BoxFit.cover,
            ),
            onTap: () {
              // Implementa la navegación a los detalles del Orden si es necesario.
              // Navigator.push(context, MaterialPageRoute(...));
            },
          );
        },
      ),
    );
  }
}
