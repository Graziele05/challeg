package com.alura.conversor;
case 1 -> converter("USD", "BRL");
case 2 -> converter("BRL", "USD");
case 3 -> converter("EUR", "BRL");
case 4 -> converter("BRL", "EUR");
case 5 -> converter("USD", "EUR");
case 6 -> converter("EUR", "USD");
case 0 -> {
        System.out.println("Encerrando... Obrigado por utilizar o conversor!");
rodando = false;
        }
default -> System.out.println("Opção inválida. Tente novamente.\n");
}
        }
        }


private void exibirOpcoes() {
    System.out.println();
    System.out.println("Escolha uma opção de conversão:");
    System.out.println(" 1) USD -> BRL");
    System.out.println(" 2) BRL -> USD");
    System.out.println(" 3) EUR -> BRL");
    System.out.println(" 4) BRL -> EUR");
    System.out.println(" 5) USD -> EUR");
    System.out.println(" 6) EUR -> USD");
    System.out.println(" 0) Sair");
    System.out.print("Opção: ");
}


private int lerOpcao() {
    while (!scanner.hasNextInt()) {
        System.out.print("Por favor, digite um número válido: ");
        scanner.next();
    }
    return scanner.nextInt();
}


private void converter(String de, String para) {
    System.out.printf("\nVocê escolheu: %s -> %s\n", de, para);
    System.out.print("Informe o valor a converter: ");
    while (!scanner.hasNextDouble()) {
        System.out.print("Valor inválido. Digite um número: ");
        scanner.next();
    }
    double valor = scanner.nextDouble();


    try {
        double taxa = client.obterTaxa(de, para);
        BigDecimal resultado = BigDecimal.valueOf(valor * taxa).setScale(2, RoundingMode.HALF_UP);


        NumberFormat nfOrigem = NumberFormat.getCurrencyInstance(moedaLocale(de));
        NumberFormat nfDestino = NumberFormat.getCurrencyInstance(moedaLocale(para));


        System.out.printf("%s em %s equivalem a %s em %s (taxa: %.6f)\n\n",
                nfOrigem.format(valor), de, nfDestino.format(resultado.doubleValue()), para, taxa);
    } catch (Exception e) {
        System.out.println("Erro ao buscar a taxa de câmbio: " + e.getMessage());
    }
}


private Locale moedaLocale(String codigo) {
    return switch (codigo) {
        case "BRL" -> new Locale("pt", "BR");
        case "USD" -> Locale.US;
        case "EUR" -> Locale.GERMANY; // Apenas para formatação; pode ajustar para outro país do Euro.
        default -> Locale.getDefault();
    };
}
}