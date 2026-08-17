# Sistema_Control_Parqueo

<h5>Emerson Omar Martínez Porras</h5>
<h5>9941-23-764</h5>

<h6>Este programa tiene como finalidad el control de los vehículos que ingresan a un parqueo tomando en cuenta la hora de entrada y salida.</h6>

<h5>Métodos creados: </h5>
<ul>
  <li>obtenerTarifa: devuelve la tarifa por hora según el tipo de vehículo</li>
  <li>obtenerNombreVehiculo: devuelve el nombre del vehículo según el tipo ingresado.</li>
  <li>calcularDescuento: devuelve el 15% de descuento si las horas son más de 8, sino, devuelve 0</li>
  <li>mostrarComprobante: imprime en pantalla el comprobante individual del vehículo</li>
  <li>calcularPago: calcular el total sin recargo(con descuento si aplica)</li>
<li>calcularPago: igual que el anterior, pero sumando el recargo por ticket perdido</li>
<li>lEntero: pide un número entero y no deja avanzar hasta que sea válido y esté en el rango</li>
<li>esNumero: revisa si un texto está formado solo por dígitos</li>
<li>leerPlaca: pide la placa y no deja que quede vacía</li>
<li>ticketPerdido: pregunta S/N y devuelve true o false</li>
<li>resumen: imprime el resumen final de toda la jornada</li>
</ul>
<h5>¿Dónde se aplicó la sobrecarga?</h5>
    La sobre carga se aplicó en los metodos calcularPago, el primero para poder calcular el total sin el regargo y el segundo para la misma acción pero con la diferencia de que se toma en cuenta el ticket perdido, que en este caso se suma. 


<h5>Casos de Prueba Utilizados</h5>
<ul>
<li>Indicar la cantidad de vehículos a ingresar (1)</li>
<li>Ingresar la placa del vehículo (445FJA)</li>
<li>Ingresar el tipo de vehículo que sea automóvil (2)</li>
<li>Indicar la hora de ingreso (8)</li>
<li>Indicar el minuto de ingreso (15)</li>
<li>Indicar la hora de salida (6)</li>
<li>Indicar el minuto de salida (11)</li>
<li>Indicar si se perdió el ticket (S)</li>
</ul>

<h5>Si se realizó el Reto Opcional</h5>
