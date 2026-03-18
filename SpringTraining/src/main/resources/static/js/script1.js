$(function () {
  const $form = $('form');

  function showError($input, message) {
    $input.addClass('is-invalid');                  // 赤枠付与
    $input.siblings('.feedback-area')               // 隣接するfeedback-area
      .text(message)                            // エラーメッセージセット
      .fadeIn();                                // 非表示 → 表示
  }

  function clearError($input) {
    $input.removeClass('is-invalid');               // 赤枠解除
    $input.siblings('.feedback-area').fadeOut();    // メッセージ非表示
  }

  function validateLogin() {
    const $input = $('#loginId');
    const val = $input.val().trim();
    if (val === '') {
      showError($input, '必須項目です');
      return false;
    } else if (!/^[a-zA-Z0-9]{6,20}$/.test(val)) {
      showError($input, '半角英数字6～20文字で入力してください');
      return false;
    } else {
      clearError($input);
      return true;
    }
  }

  function validateName() {
    const $input = $('#name');
    const val = $input.val().trim();
    if (val === '') {
      showError($input, '必須項目です');
      return false;
    } else if (val.length > 10) {
      showError($input, '10文字以内で入力してください');
      return false;
    } else {
      clearError($input);
      return true;
    }
  }

  function validatePassword() {
    const $input = $('#password');
    const val = $input.val().trim();
    if (val === '') {
      showError($input, '必須項目です');
      return false;
    } else if (!/^[\x21-\x7E]{6,20}$/.test(val)) {
      showError($input, '半角6～20文字で入力してください');
      return false;
    } else {
      clearError($input);
      return true;
    }
  }

  function validatePasswordConfirm() {
  const $input = $('#passwordConfirm');
  const val = $input.val().trim();
  const passwordVal = $('#password').val().trim();

  // 両方空 → OK（編集なので変更しない）
  if (passwordVal === '' && val === '') {
    clearError($input);
    return true;
  }

  // 確認だけ空 → 必須
  if (val === '') {
    showError($input, 'パスワード（確認用）は必須項目です');
    return false;
  }

  // パスワードが空で確認だけ入力 → 不一致エラー
  if (passwordVal === '') {
    showError($input, 'パスワードが一致しません');
    return false;
  }

  // 不一致チェック
  if (val !== passwordVal) {
    showError($input, 'パスワードが一致しません');
    return false;
  }

  // OK
  clearError($input);
  return true;
}

  $form.on('submit', function (e) {
    const validLogin = validateLogin();
    const validName = validateName();
    const validPassword = validatePassword();
    const validPasswordConfirm = validatePasswordConfirm();

    if (!(validLogin && validName && validPassword && validPasswordConfirm)) {
      e.preventDefault(); 
    }
  });

  const branchDepartments = {
    1: [1, 2], // 本社 → 総務人事部, 情報管理部
    2: [3, 4], // A支社 → 営業部, 技術部
    3: [3, 4], // B支社
    4: [3, 4]  // C支社
  };

  const allDepartments = {
    1: "総務人事部",
    2: "情報管理部",
    3: "営業部",
    4: "技術部"
  };

  function updateDepartments(branchId) {
    const $deptSelect = $('#department');
    $deptSelect.empty();
    $deptSelect.append('<option value=""></option>'); 
    if (branchDepartments[branchId]) {
      branchDepartments[branchId].forEach(deptId => {
        $deptSelect.append(`<option value="${deptId}">${allDepartments[deptId]}</option>`);
      });
    }
  }

  $('#branch').on('change', function () {
    const branchId = $(this).val();
    updateDepartments(branchId);
  });

  const initialBranch = $('#branch').val();
  if (initialBranch) {
    updateDepartments(initialBranch);
  }
});