$(function () {

  // Mostrar / ocultar contraseña
  $('#regTogglePass').on('click', function () {
    var $input = $('#regPassword');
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
      if ($input.attr('id') === 'regPassword') {
        ok = ok && $input.val().length >= 8;
      }

      $input.toggleClass('is-invalid', !ok);
      if (!ok) valid = false;
    });

    if ($('#regPassword').val() !== $('#regConfirmPassword').val()) {
      $('#regConfirmPassword').addClass('is-invalid');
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