const empleados = [
    { nombre: "Ana", departamento: "ventas", salario: 2000 },
    { nombre: "Luis", departamento: "sistemas", salario: 3500 },
    { nombre: "Maria", departamento: "ventas", salario: 2200 },
    { nombre: "Pedro", departamento: "sistemas", salario: 4000 },
    { nombre: "Rosa", departamento: "rrhh", salario: 1800 }
];


const sistemas = empleados.filter(e => e.departamento === "sistemas");
const salario = empleados.map( e => e.salario);

const total = salario.reduce((acumulado, salario) => acumulado + salario, 0 )

const empleadoMaxSalario = empleados.reduce((max , e) => e.salario > max.salario ? e : max, empleados[0] )

console.log({sistemas,salario,total,empleadoMaxSalario})