// const productos = [
//     { nombre: "Laptop", precio: 1500, categoria: "electronico" },
//     { nombre: "Camisa", precio: 45, categoria: "ropa" },
//     { nombre: "Celular", precio: 800, categoria: "electronico" },
//     { nombre: "Pantalon", precio: 60, categoria: "ropa" },
//     { nombre: "Tablet", precio: 600, categoria: "electronico" }
// ];

// const electronico = productos.filter(p => p.categoria === "electronico")
// const nombres = electronico.map(p => p.nombre);
// const baratos = productos.filter(p => p.precio < 100);




// async function obtenerPrecio() {
//     return new Promise((resolve) =>{
//         setTimeout(() =>{
//             resolve(1000)
//         }, 1000)
//     })
// }

// async function mostrar() {
//     const precio = await obtenerPrecio();
//     console.log(precio);
// }

// mostrar();

const nombre = document.getElementById("nombre");
const precio = document.getElementById("precio");
const lista = document.getElementById("lista")
const agregarbtn = document.getElementById("agregar")


agregarbtn.addEventListener("click",() => {
    const li = document.createElement("li");
    li.textContent = `${nombre.value} - $${precio.value}`
    lista.appendChild(li);
})

