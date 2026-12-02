$(function () {

  // Mostrar / ocultar contraseña
  $('#togglePass').on('click', function () {
    var $input = $('#password');
    var visible = $input.attr('type') === 'text';
    $input.attr('type', visible ? 'password' : 'text');
    $(this).find('i').toggleClass('bi-eye bi-eye-slash');
    $(this).attr('aria-label', visible ? 'Mostrar contraseña' : 'Ocultar contraseña');
  });

  // Validación antes de enviar. El backend igual debería validar de nuevo.
  $('#registroForm').on('submit', function (e) {
    var valid = true;

    $(this).find('input[required]').each(function () {
      var $input = $(this);
      var value = $.trim($input.val());
      var ok = value !== '';

      if ($input.attr('type') === 'email') {
        ok = ok && /^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(value);
      }
      if ($input.attr('id') === 'password') {
        ok = ok && $input.val().length >= 8;
      }

      $input.toggleClass('is-invalid', !ok);
      if (!ok) valid = false;
    });

    if ($('#password').val() !== $('#confirmPassword').val()) {
      $('#confirmPassword').addClass('is-invalid');
      valid = false;
    }

    if (!valid) {
      e.preventDefault();
    }
  });

  // Limpiar el error de un campo al escribir
  $('#registroForm input').on('input', function () {
    $(this).removeClass('is-invalid');
  });
});
