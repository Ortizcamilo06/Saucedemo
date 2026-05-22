#language: es
  Característica: seleccionar y visualizar dos productos en el carrito de compras

    Escenario: ingresar login, seleccionar productos e ir al carrito de compras y listarlos
    Dado que el usuario este en la pagina de login de Saucedemo
    Cuando  realice el loggin ingresando contraseña y usuario
    Y en la pagina principal agregue la opción seis desde el botón agregar al carrito
    Y ingresa al producto cinco, agrega al carrito e ingresa al carrito de compras
    Entonces deberia ver los dos productos seleccionados