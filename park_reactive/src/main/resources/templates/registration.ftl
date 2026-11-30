<#ftl output_format="HTML">
<!DOCTYPE html>
<html lang="uk">
<head>
    <meta charset="UTF-8">
    <title>Реєстрація – система «Парк»</title>
    <style>
        body { font-family: Arial, sans-serif; background: #f2f6f0; }
        .card { width: 340px; margin: 80px auto; padding: 24px 28px; background: #fff;
                border-radius: 8px; box-shadow: 0 2px 8px rgba(0,0,0,.15); }
        h2 { margin-top: 0; color: #2e6b30; }
        label { display: block; margin: 12px 0 4px; }
        input { width: 100%; padding: 8px; box-sizing: border-box; }
        button { margin-top: 18px; width: 100%; padding: 10px; background: #2e6b30;
                 color: #fff; border: none; border-radius: 4px; cursor: pointer; }
        .error { color: #b00020; margin-top: 10px; }
        .hint { margin-top: 14px; font-size: 14px; }
    </style>
</head>
<body>
<div class="card">
    <h2>Реєстрація в системі «Парк»</h2>
    <form method="post" action="/registration">
        <label for="username">Логін</label>
        <input id="username" name="username" value="${username!''}" required>
        <label for="password">Пароль</label>
        <input id="password" name="password" type="password" required>
        <button type="submit">Зареєструватися</button>
    </form>
    <#if error??>
        <div class="error">${error}</div>
    </#if>
    <div class="hint">Вже є акаунт? <a href="/login">Увійти</a></div>
</div>
</body>
</html>
