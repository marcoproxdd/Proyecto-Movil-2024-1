class Orden {
  final int id;
  final String nombre;
  final double precio;
  final String imagen;
  final String descripcion;

  // Usar un valor por defecto para hacer el parámetro opcional
  const Orden({
    required this.id,
    required this.nombre,
    required this.precio,
    required this.imagen,
    required this.descripcion,
  });
}

final variados = [
  Orden(
      id: 1,
      nombre: "Pizza Formaggio Classica",
      precio: 8.25,
      imagen: "assets/sam1.jpeg",
      descripcion:
          "Una tentadora fusión de quesos cuidadosamente seleccionados sobre una base de masa finamente elaborada. Funde tus sentidos con la combinación perfecta de mozzarella fresca, queso parmesano gratinado y queso de cabra suave. Cada mordisco es una explosión de cremosidad y sabor, creando una experiencia clásica e inolvidable para los amantes del queso."),
  Orden(
      id: 2,
      nombre: "Pizza New York",
      precio: 10.55,
      imagen: "assets/sam2.jpeg",
      descripcion:
          "La pizza estilo New York es famosa por su corteza delgada y crujiente, cubierta generosamente con queso mozzarella derretido y salsa de tomate vibrante. Generalmente se adorna con hojas de albahaca fresca y se corta en grandes rebanadas plegables. El queso está perfectamente fundido y ligeramente dorado en la parte superior, ofreciendo una experiencia deliciosa en cada mordida."),
  Orden(
      id: 3,
      nombre: "Pizza Tropical Hawaiana",
      precio: 9.95,
      imagen: "assets/sam3.jpeg",
      descripcion:
          "Una deliciosa combinación de sabores tropicales en cada rebanada. La base de masa, perfectamente horneada, se encuentra adornada con una generosa capa de salsa de tomate dulce y cremosa. Sobre esta base vibrante, se distribuyen trozos jugosos de piña fresca, que aportan un toque de dulzura natural y un sabor refrescante."),
];

final premium = [
  Orden(
      id: 4,
      nombre: "Pizza El TikToker",
      precio: 17.50,
      imagen: "assets/images/sanguchito1.jpg",
      descripcion:
          "La pizza es colorida y vibrante, con ingredientes dispuestos para representar elementos famosos de TikTok, como el logo de la aplicación, movimientos de baile y tendencias virales."),
  Orden(
      id: 5,
      nombre: "Pizza Premium Italiana",
      precio: 19.75,
      imagen: "assets/images/sanguchito2.jpg",
      descripcion:
          "Esta exquisita pizza premium italiana presenta una masa perfectamente horneada, con una corteza dorada y crujiente. Está cubierta con una rica salsa de tomate, mozzarella fresca, finas lonchas de prosciutto, hojas de rúcula, tomates cherry y un toque de glaseado balsámico."),
  Orden(
      id: 6,
      nombre: "Pizza the work",
      precio: 22.00,
      imagen: "assets/images/sanguchito3.jpg",
      descripcion:
          "Esta deliciosa pizza tiene una corteza dorada y crujiente, cubierta con una rica salsa de tomate, queso mozzarella derretido, hojas frescas de albahaca, rodajas de pepperoni, aceitunas negras y un toque de queso parmesano rallado. La imagen está ambientada en una mesa rústica de madera con ingredientes adicionales como tomates, aceite de oliva y un cortador de pizza, creando una atmósfera cálida y acogedora."),
];

final bebidas = [
  Orden(
      id: 7,
      nombre: "Malteada de limón",
      precio: 3.75,
      imagen: "assets/images/bebida1.jpg",
      descripcion:
          "La malteada de limón es una bebida refrescante y vibrante que combina la acidez cítrica del limón con la cremosidad suave de la leche y el helado de vainilla. Esta malteada ofrece un equilibrio perfecto entre dulzura y acidez, creando una experiencia de sabor única y revitalizante. Ideal para los días calurosos, su textura espesa y su sabor brillante proporcionan un placer indulgente, elevando cualquier momento a una ocasión especial."),
  Orden(
      id: 8,
      nombre: "Malteada de maracuyá",
      precio: 3.75,
      imagen: "assets/images/bebida2.jpg",
      descripcion:
          "Disfruta de una malteada de maracuyá exquisita y sofisticada. Hecha con helado de vainilla de alta calidad y pulpa de maracuyá natural, ofrece una textura cremosa y un sabor exótico. Decorada con crema batida y una rodaja de maracuyá fresca, esta bebida equilibra dulzura y acidez, proporcionando una experiencia de sabor única y refinada."),
];
