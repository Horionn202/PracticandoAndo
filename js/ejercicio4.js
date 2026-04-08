const productos = ["carro","moto","camion","avion"];

console.log(productos[0], productos[3]);

productos.push("mototaxi");

const precios = [32,55,25,19,60];

const caro = precios.filter(precios=> precios > 50 );

console.log(caro);

const conDescuento = precios.map ( precios => precios - (precios / 10));

console.log(conDescuento);


