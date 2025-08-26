entrada = IO.gets("") |> String.trim()
[nombre, horas_str, valor_str] = String.split(entrada, ",")

horas = String.to_integer(horas_str)

# Permite que valor_str sea "10" o "10.0"
valor =
  case Float.parse(valor_str) do
    {v, _} -> v
    :error -> 0.0
  end

salario_neto =
  if horas > 160 do
    horas_extra = horas - 160
    salario_base = 160 * valor
    salario_extra = horas_extra * valor * 1.25
    salario_base + salario_extra
  else
    horas * valor
  end

IO.puts("Empleado: #{nombre}\nSalario neto: $#{:erlang.float_to_binary(salario_neto, decimals: 2)}")
