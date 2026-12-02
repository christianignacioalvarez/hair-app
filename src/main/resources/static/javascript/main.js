$(function () {

  // Año actual en el pie de página
  $('#year').text(new Date().getFullYear());

  // Mostrar / ocultar contraseña
  $('#togglePass').on('click', function () {
    var $input = $('#password');
    var visible = $input.attr('type') === 'text';
    $input.attr('type', visible ? 'password' : 'text');
    $(this).find('i').toggleClass('bi-eye bi-eye-slash');
    $(this).attr('aria-label', visible ? 'Mostrar contraseña' : 'Ocultar contraseña');
  });

  // Validación simple y envío del login
  $('#loginForm').on('submit', function (e) {
    var $form = $(this);
    var valid = true;

    $form.find('input[required]').each(function () {
      var empty = $.trim($(this).val()) === '';
      $(this).toggleClass('is-invalid', empty);
      if (empty) valid = false;
    });

    if (!valid) {
      e.preventDefault();
      return;
    }

    /*
     * Opción A (por defecto): el formulario se envía normal a /login (POST).
     * Es lo que espera Spring Security con form login.
     *
     * Opción B: si tenés un endpoint REST propio, descomentá este bloque
     * y ajustá la URL y los nombres de los campos.
     *
     * e.preventDefault();
     * $.ajax({
     *   url: '/api/auth/login',
     *   method: 'POST',
     *   contentType: 'application/json',
     *   data: JSON.stringify({
     *     username: $('#username').val(),
     *     password: $('#password').val()
     *   })
     * }).done(function () {
     *   window.location.href = '/dashboard';
     * }).fail(function () {
     *   $('#loginError').removeClass('d-none')
     *     .text('Usuario o contraseña incorrectos.');
     * });
     */
  });

  // Limpiar errores al escribir
  $('#loginForm input').on('input', function () {
    $(this).removeClass('is-invalid');
    $('#loginError').addClass('d-none');
  });

  // Limpiar el formulario al cerrar el modal
  $('#loginModal').on('hidden.bs.modal', function () {
    $('#loginForm')[0].reset();
    $('#loginForm input').removeClass('is-invalid');
    $('#loginError').addClass('d-none');
  });

  // Enfocar el usuario al abrir el modal
  $('#loginModal').on('shown.bs.modal', function () {
    $('#username').trigger('focus');
  });

  // Si Spring redirige a /?error, mostrar el mensaje y abrir el modal
  if (new URLSearchParams(window.location.search).has('error')) {
    $('#loginError').removeClass('d-none').text('Usuario o contraseña incorrectos.');
    new bootstrap.Modal('#loginModal').show();
  }
});
