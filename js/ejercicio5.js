const productos = {
    nombre : "carro",
    precio : 44,
    stock : 2,
    
    descripcion: function () {
        return `${this.nombre}, ${this.precio} `
    }
};

console.log(productos.nombre);
console.log(productos.precio);
console.log(productos.stock);
console.log(productos.descripcion());

productos.categoria = "automovil";

const {nombre, precio} = productos;
console.log(nombre, precio);
