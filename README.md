# Venta-Boletas-Conciertos
Aplicación de escritorio con interfaz gráfica (GUI) para la gestión y venta de boletas de conciertos, desarrollada bajo una arquitectura en capas que separa responsabilidades.

---

## 1. Requerimientos Funcionales (RF)
* **RF-01 (Inicio de sesión):** El sistema debe presentar una ventana de login que valide el ingreso con el usuario `Operario` y la contraseña `Caliventas`.
* **RF-02 (Acceso a ventana principal):** Si las credenciales ingresadas son correctas, el sistema debe desplegar automáticamente la segunda ventana principal.
* **RF-03 (Navegación por pestañas):** La ventana principal debe contar con 3 pestañas en la parte superior denominadas: **Eventos**, **Comprar** y **Cerrar sesión**.
* **RF-04 (Carrusel de eventos):** Al hacer clic en la pestaña **Eventos**, el sistema debe mostrar un carrusel de imágenes con un mínimo de 3 conciertos para fechas próximas.
* **RF-05 (Registro de compra):** La segunda pestaña debe habilitar un formulario donde el cliente registre su primer nombre, primer apellido, cédula, seleccione el evento e indique la cantidad de boletas a comprar.
* **RF-06 (Selección de método de pago):** Al terminar el registro de datos, se deben habilitar 2 seleccionadores para escoger si las boletas serán canceladas con **tarjeta débito** o **tarjeta de crédito**.
* **RF-07 (Resumen en área de visualización):** Una vez confirmada la operación, toda la información de la compra debe pasar y mostrarse en un área de texto dentro de la interfaz.
* **RF-08 (Cierre de sesión):** Al hacer clic en la última pestaña (**Cerrar sesión**), el sistema debe cerrar la ventana actual y redireccionar de nuevo a la ventana de login.

## 2. Requerimientos No Funcionales (RNF)
* **RNF-01 (Identidad visual):** La interfaz gráfica debe contar con una paleta de colores definida, tipografías legibles y el logo oficial de la empresa.
* **RNF-02 (Arquitectura del software):** El código del proyecto debe estar estructurado en una arquitectura en capas (`datos`, `negocio`, `interfaz`) para separar responsabilidades.
* **RNF-03 (Validación de entradas):** El sistema debe impedir el procesamiento de compras si existen campos vacíos o datos inválidos.
* **RNF-04 (Control de versiones):** El proyecto completo y su documentación de requerimientos deben estar alojados en un repositorio público en GitHub.

## 3. Requerimientos de Dominio (RD)
* **RD-01 (Restricción por cédula):** Por criterios internos de la organización, por cada número de cédula registrada solo se pueden comprar un máximo de **3 boletas** en total.
* **RD-02 (Medios de pago autorizados):** Las ventas de boletería únicamente aceptan pagos mediante tarjeta débito o tarjeta de crédito.

## 4. Requerimientos de Interfaz (RI)
* **RI-01 (Pantalla de Login):** Ventana inicial con campos de texto para usuario y contraseña, botón de ingreso y logotipo de la empresa.
* **RI-02 (Contenedor de pestañas):** Barra superior en la segunda ventana con las 3 pestañas claramente identificadas (*Eventos*, *Comprar*, *Cerrar sesión*).
* **RI-03 (Componente carrusel):** Visualizador de imágenes con controles para recorrer los próximos conciertos disponibles en la pestaña *Eventos*.
* **RI-04 (Formulario y área de resumen):** Campos etiquetados para los datos del comprador, dos seleccionadores (RadioButtons) para tarjeta débito/crédito y un área de texto (`TextArea`) para visualizar el comprobante de compra.
