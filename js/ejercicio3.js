function sumar (dato1,dato2){
    return dato1 + dato2
}

const sumarArrow = (dato1,dato2)  => {
    return dato1 + dato2
}

function presentar(nombre, edad = 18){
    return `Me llamo ${nombre} y tengo ${edad} años `
}

console.log(sumar(3,2), sumarArrow(3,2), presentar())