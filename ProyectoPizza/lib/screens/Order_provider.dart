import 'package:cloud_firestore/cloud_firestore.dart';
import 'package:flutter/material.dart';

class Orden {
  final String id;
  final String nombreCliente;
  final String direccion;
  final List<String> items;

  Orden({
    required this.id,
    required this.nombreCliente,
    required this.direccion,
    required this.items,
  });

  Map<String, dynamic> toMap() {
    return {
      'nombreCliente': nombreCliente,
      'direccion': direccion,
      'items': items,
    };
  }

  factory Orden.fromMap(Map<String, dynamic> map, String id) {
    return Orden(
      id: id,
      nombreCliente: map['nombreCliente'],
      direccion: map['direccion'],
      items: List<String>.from(map['items']),
    );
  }
}

class OrderProvider with ChangeNotifier {
  final FirebaseFirestore _firestore = FirebaseFirestore.instance;

  Future<void> addOrder(Orden orden) async {
    await _firestore.collection('ordenes').add(orden.toMap());
  }

  Future<List<Orden>> getOrders() async {
    QuerySnapshot snapshot = await _firestore.collection('ordenes').get();
    return snapshot.docs
        .map((doc) => Orden.fromMap(doc.data() as Map<String, dynamic>, doc.id))
        .toList();
  }

  Future<void> updateOrder(Orden orden) async {
    await _firestore.collection('ordenes').doc(orden.id).update(orden.toMap());
  }

  Future<void> deleteOrder(String id) async {
    await _firestore.collection('ordenes').doc(id).delete();
  }
}
