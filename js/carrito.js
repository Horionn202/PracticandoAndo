
const listaCarrito = document.getElementById("listaCarrito")
const carritoVacio = document.getElementById("carritoVacio")
const contenedor = document.querySelector(".productos");

    contenedor.addEventListener("click", (e) => {
        const producto = e.target.parentElement;
        const nombre = producto.dataset.nombre;
        const precio = producto.dataset.precio;
        const li = document.createElement("li")

        if (e.target.classList.contains("btn-agregar")) {
           li.innerHTML = `
                <span class="item-nombre">${nombre}</span>
                <span class="item-precio">$${precio}</span>
                <button class="btn-eliminar">✕</button>
            `
            listaCarrito.appendChild(li)

            carritoVacio.textContent = ""
        }  
         actualizarTotal()

        
    });

    listaCarrito.addEventListener("click", (e) =>{
        if(e.target.classList.contains("btn-eliminar")){
            e.target.parentElement.remove();
             actualizarTotal()  
         if (listaCarrito.querySelectorAll("li").length === 0) {
                carritoVacio.textContent = "Tu carrito esta vacio";
            } 
        }
        
               
    })


    function actualizarTotal(){
        const precio = listaCarrito.querySelectorAll(".item-precio")
        let suma = 0

        precio.forEach(p => {
            suma += Number(p.textContent.replace("$",""))
        })
        document.getElementById("total").textContent = "$" + suma
    }



