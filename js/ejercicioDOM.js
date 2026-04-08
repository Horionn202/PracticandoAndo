const nombre = document.getElementById("nombre")
const nota = document.getElementById("nota")
const btn = document.getElementById("btn")
const lista = document.getElementById("lista")
const promedio = document.getElementById("promedio")

const notas = [];


btn.addEventListener("click", () => {
    const li = document.createElement("li")
    const valor = Number(nota.value)

    if(valor > 20 ){
        console.log("nota invalida")
        return;
    }else if (valor < 0) {
        console.log("nota invalida")
        return;
    }  else{
        li.textContent = `Nombre: ${nombre.value} -  NOTA: ${nota.value}`
        lista.appendChild(li)       
    }

       notas.push(valor);
     const total =  notas.reduce((acc,n) => acc + n,0);
     const p = total/notas.length

     promedio.textContent = `Promedio: ${p}`;

})



    




