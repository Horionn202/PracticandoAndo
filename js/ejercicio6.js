function obtenerPrecio(){
    return new Promise((resolve) => {
        setTimeout(() => {
            resolve(99)
        }, 1000);
    })
};


async function mostrarPrecio() {
    try {
        const precio = await obtenerPrecio();
        console.log( `El precio es: ${precio}`);
    } catch (error) {
        console.log("Error",error);
    }
}

mostrarPrecio();

function obtenerNombre() {
    return new Promise((resolve) => {
        let nombre = "Rafael";
        setTimeout(() => {
            resolve(nombre)
        }, 1000);
    })
}

async function mostrarNombre() {
    try {
        let nombre = await obtenerNombre();
        console.log(`Bienvenido, ${nombre}!`);
    } catch (error) {
        console.log("error", error);
    }
}

mostrarNombre();


function verificarEdad(edad) {
    return new Promise((resolve, reject) => {
        if (edad >= 18) {
            resolve("Mayor de edad")
        } else {
            reject("menor de edad")
        }
    })
}

async function verificar(edad) {
      
    try {
      let resultado = await verificarEdad(edad);
      console.log(`tu edad es, ${resultado}!`) 
    } catch (error) {
        console.log("menor de edad")
    }
}


function obtenerApellido(){
    return new Promise((resolve ) => {
        let apellido = "Deza"
        setTimeout(() => {
            resolve(apellido)
        }, 1000);
    })
}

async function mostrarNombreCompleto() {
    try {
        const [nombre,apellido] = await Promise.all([obtenerNombre(),obtenerApellido()])
        console.log(nombre, apellido);
    } catch (error) {
        console.log("Error", error)
    }
}

mostrarNombreCompleto();


function obtenerUsuario(){
    return new Promise((resolve) => {
        const usuario = "admin"
        setTimeout(() => {
            resolve(usuario)
        }, 2000);
    })
}

function obtenerContraseña(){
    return new Promise((resolve, reject) => {
        const password = "2204Ads"
        setTimeout(() => {
            resolve(password)
        }, 3000);
    })
}


async function mostrarCredenciales() {
    try {
        const [usuario,password] = await Promise.all([obtenerUsuario(),obtenerContraseña()])
        console.log(usuario,password)
    } catch (error) {
        console.log("error",error);
    }
}

mostrarCredenciales();