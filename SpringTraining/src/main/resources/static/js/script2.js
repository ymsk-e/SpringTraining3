$(document).ready(function() {
    $('.toggle-btn').on('click', function() {
        var $btn = $(this);
        var $td = $btn.closest('td');
        var $badge = $td.find('.badge');
        var userId = $btn.data('id'); // ボタンから直接IDを取得

        if(!userId) {
            console.error('User IDが取得できません');
            return;
        }

        var action = $btn.val(); // "停止" または "復活"
        var confirmMsg = (action === "停止") ? "停止しますか？" : "復活しますか？";

        if(!confirm(confirmMsg)) return;

        // サーバーにPOSTしてDB更新
        $.post('/users/toggle/' + userId, { 
                action: action === "停止" ? "stop" : "activate" 
            })
            .done(function(response) {
                // 成功したら画面を更新
                location.reload();
                if(response.active) {
                    $badge.text("稼働中")
                          .removeClass('badge-stopped')
                          .addClass('badge-active');
                    $btn.val("停止");
                } else {
                    $badge.text("停止中")
                          .removeClass('badge-active')
                          .addClass('badge-stopped');
                    $btn.val("復活");
                }
            })
            .fail(function(xhr) {
                alert("DB更新に失敗しました: " + xhr.status);
            });
    });
});