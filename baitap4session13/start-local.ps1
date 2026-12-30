$ErrorActionPreference = 'Stop'
$configDir = Join-Path $env:LOCALAPPDATA 'MicroservicesExercises\session13-identity'
$jwtFile = Join-Path $configDir 'jwt-login.properties'
if (!$env:JWT_SECRET -and !(Test-Path -LiteralPath $jwtFile)) {
    [void][IO.Directory]::CreateDirectory($configDir)
    $key = [byte[]]::new(32)
    $rng = [Security.Cryptography.RandomNumberGenerator]::Create()
    try { $rng.GetBytes($key) } finally { $rng.Dispose() }
    [IO.File]::WriteAllText($jwtFile, 'JWT_SECRET=' + [Convert]::ToBase64String($key))
}

$db = Join-Path $env:LOCALAPPDATA 'MicroservicesExercises\session11-baitap1-medicines'
$ports = [Net.NetworkInformation.IPGlobalProperties]::GetIPGlobalProperties().GetActiveTcpListeners().Port
if (55443 -notin $ports) {
    $pg = Start-Process -FilePath "$env:ProgramFiles\PostgreSQL\18\bin\pg_ctl.exe" -WorkingDirectory $db -WindowStyle Hidden -PassThru -ArgumentList 'start -D pgdata -l server.log -o "-h 127.0.0.1 -p 55443" -w -t 20'
    if (-not $pg.WaitForExit(25000) -or $pg.ExitCode -ne 0) { throw 'PostgreSQL startup failed' }
}
