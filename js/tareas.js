const inputTarea = document.getElementById("inputTarea")
const btnAgregar = document.getElementById("btnAgregar")
const filtroTodas = document.getElementById("filtroTodas")
const filtroPendientes = document.getElementById("filtroPendientes")
const filtroCompletadas = document.getElementById("filtroCompletadas")
const numeroPendientes = document.getElementById("numeroPendientes")
const listaTareas = document.getElementById("listaTareas")
const mensajeVacio = document.getElementById("mensajeVacio")
const btnLimpiar = document.getElementById("btnLimpiar")
const btnEliminar = document.getElementsByClassName("#btnEliminar")



    btnAgregar.addEventListener("click", () =>{
        if (inputTarea.value === "") return;

                const li = document.createElement("li")
        li.classList.add("tarea")

        li.innerHTML = `
        <div class = "checkbox"> </div> 
        <span class = "texto-tarea"> ${inputTarea.value} </span>
        <button class = "btnEliminar"> X </button> 
        `
        listaTareas.appendChild(li)
        inputTarea.value = ""

        actualizarContador()
        
    })

    inputTarea.addEventListener("keydown", (e) =>{
        if (e.key ==="Enter"){
            btnAgregar.click()
        }

        actualizarContador()
     })

     listaTareas.addEventListener("click",(e) =>{
        if(e.target.classList.contains("checkbox")){
            const li = e.target.parentElement;
            li.classList.toggle("completada")
            e.target.classList.toggle("marcado")
            e.target.textContent = e.target.classList.contains("marcado") ? "✓" : ""
        }

        if(e.target.classList.contains("btnEliminar")){
            e.target.parentElement.remove()
        }
        actualizarContador()
     })


     function actualizarContador(){
        const pendiente = listaTareas.querySelectorAll(".tarea:not(.completada)").length
        numeroPendientes.textContent = pendiente
     }

     filtroTodas.addEventListener("click",() =>{
        document.querySelectorAll(".filtro").forEach(f => f.classList.remove("activo"))
        filtroTodas.classList.add("activo")
        listaTareas.querySelectorAll(".tarea").forEach(t => t.style.display="")
     })

     filtroPendientes.addEventListener("click", () =>{
        document.querySelectorAll(".filtro").forEach(f => f.classList.remove("activo"))
        filtroPendientes.classList.add("activo")
        listaTareas.querySelectorAll(".tarea").forEach(t => {
        t.style.display = t.classList.contains("completada") ? "none" : "";
        })
     })

     filtroCompletadas.addEventListener("click",() =>{
        document.querySelectorAll(".filtro").forEach(f => f.classList.remove("activo"))
        filtroCompletadas.classList.add("activo")
        listaTareas.querySelectorAll(".tarea").forEach(t => {
        t.style.display = t.classList.contains("completada") ? "" : "none"
        })
     })

     btnLimpiar.addEventListener("click", () =>{
         listaTareas.querySelectorAll(".completada").forEach(t => t.remove())
         actualizarContador()
     })
    

    


  

