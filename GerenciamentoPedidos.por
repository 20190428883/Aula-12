algoritmo "GerenciamentoPedidos"
var
    id, qtd, opcao, pos, idbusca : inteiro
    nome_cliente, item, tipo : cadeia
    valor : real

    id_pedido[20] : inteiro
    nome[20], item_pedido[20], tipo_pedido[20] : cadeia
    quantidade[20] : inteiro
    valor_total[20] : real
    tamanho : inteiro

inicio
    tamanho <- 0

    repita
        escreval("\n---+++++-- SISTEMA DE GERENCIAMENTO DE PEDIDOS --++++---")
        escreval("1 - Inserir pedido URGENTE (+20%)")
        escreval("2 - Inserir pedido PRIORITÁRIO (+10%)")
        escreval("3 - Inserir pedido NORMAL")
        escreval("4 - Remover pedido ATENDIDO (início)")
        escreval("5 - Cancelar ÚLTIMO pedido")
        escreval("6 - Cancelar pedido em POSIÇÃO específica")
        escreval("7 - Buscar pedido por ID")
        escreval("8 - Mostrar LISTA COMPLETA")
        escreval("0 - Sair")
        escreva("Escolha uma opção: ")
        leia(opcao)

        escolha opcao

        caso 1:
            se tamanho >= 20 entao
                escreval(" Pico de demanda! Lista cheia.")
            senao
                escreva("ID do pedido: ") leia(id)
                se existeId(id, tamanho, id_pedido) entao
                    escreval(" Pedido duplicado! ID já existe!")
                senao
                    escreva("Nome do cliente: ") leia(nome_cliente)
                    escreva("Item: ") leia(item)
                    escreva("Quantidade: ") leia(qtd)
                    escreva("Valor unitário: R$") leia(valor)
                    tipo <- "Urgente"
                    valor <- (valor * 1.2) * qtd

                    para i de tamanho ate 1 passo -1 faca
                        id_pedido[i] <- id_pedido[i-1]
                        nome[i] <- nome[i-1]
                        item_pedido[i] <- item_pedido[i-1]
                        quantidade[i] <- quantidade[i-1]
                        valor_total[i] <- valor_total[i-1]
                        tipo_pedido[i] <- tipo_pedido[i-1]
                    fimpara

                    id_pedido[0] <- id
                    nome[0] <- nome_cliente
                    item_pedido[0] <- item
                    quantidade[0] <- qtd
                    valor_total[0] <- valor
                    tipo_pedido[0] <- tipo

                    tamanho <- tamanho + 1
                    escreval(" Pedido URGENTE adicionado com sucesso!")
                fimse
            fimse
        pare

        caso 2:
            se tamanho >= 20 entao
                escreval("Pico de demanda! Lista cheia.")
            senao
                escreva("ID do pedido: ") leia(id)
                se existeId(id, tamanho, id_pedido) entao
                    escreval("Pedido duplicado! ID já existe!")
                senao
                    escreva("Nome do cliente: ") leia(nome_cliente)
                    escreva("Item: ") leia(item)
                    escreva("Quantidade: ") leia(qtd)
                    escreva("Valor unitário: R$") leia(valor)
                    tipo <- "Prioritário"
                    valor <- (valor * 1.1) * qtd
                    meio <- tamanho / 2

                    para i de tamanho ate meio+1 passo -1 faca
                        id_pedido[i] <- id_pedido[i-1]
                        nome[i] <- nome[i-1]
                        item_pedido[i] <- item_pedido[i-1]
                        quantidade[i] <- quantidade[i-1]
                        valor_total[i] <- valor_total[i-1]
                        tipo_pedido[i] <- tipo_pedido[i-1]
                    fimpara

                    id_pedido[meio] <- id
                    nome[meio] <- nome_cliente
                    item_pedido[meio] <- item
                    quantidade[meio] <- qtd
                    valor_total[meio] <- valor
                    tipo_pedido[meio] <- tipo

                    tamanho <- tamanho + 1
                    escreval("Pedido PRIORITÁRIO inserido no meio da lista!")
                fimse
            fimse
        pare

        caso 3:
            se tamanho >= 20 entao
                escreval("Pico de demanda! Lista cheia.")
            senao
                escreva("ID do pedido: ") leia(id)
                se existeId(id, tamanho, id_pedido) entao
                    escreval("Pedido duplicado! ID já existe!")
                senao
                    escreva("Nome do cliente: ") leia(nome_cliente)
                    escreva("Item: ") leia(item)
                    escreva("Quantidade: ") leia(qtd)
                    escreva("Valor unitário: R$") leia(valor)
                    tipo <- "Normal"
                    valor <- valor * qtd

                    id_pedido[tamanho] <- id
                    nome[tamanho] <- nome_cliente
                    item_pedido[tamanho] <- item
                    quantidade[tamanho] <- qtd
                    valor_total[tamanho] <- valor
                    tipo_pedido[tamanho] <- tipo

                    tamanho <- tamanho + 1
                    escreval("Pedido NORMAL adicionado ao fim da lista!")
                fimse
            fimse
        pare

        caso 4:
            se tamanho = 0 entao
                escreval("Nenhum pedido para atender!")
            senao
                escreval("Pedido atendido e removido: ", id_pedido[0], " - ", nome[0])
                para i de 0 ate tamanho-2 faca
                    id_pedido[i] <- id_pedido[i+1]
                    nome[i] <- nome[i+1]
                    item_pedido[i] <- item_pedido[i+1]
                    quantidade[i] <- quantidade[i+1]
                    valor_total[i] <- valor_total[i+1]
                    tipo_pedido[i] <- tipo_pedido[i+1]
                fimpara
                tamanho <- tamanho - 1
            fimse
        pare

        caso 5:
            se tamanho = 0 entao
                escreval("Nenhum pedido para cancelar!")
            senao
                escreval("Pedido cancelado: ", id_pedido[tamanho-1], " - ", nome[tamanho-1])
                tamanho <- tamanho - 1
            fimse
        pare

        caso 6:
            se tamanho = 0 entao
                escreval("Nenhum pedido para cancelar!")
            senao
                escreva("Informe a posição (0 até ", tamanho-1, "): ")
                leia(pos)
                se (pos < 0) ou (pos >= tamanho) entao
                    escreval("Posição inválida!")
                senao
                    escreval("Pedido cancelado: ", id_pedido[pos], " - ", nome[pos])
                    para i de pos ate tamanho-2 faca
                        id_pedido[i] <- id_pedido[i+1]
                        nome[i] <- nome[i+1]
                        item_pedido[i] <- item_pedido[i+1]
                        quantidade[i] <- quantidade[i+1]
                        valor_total[i] <- valor_total[i+1]
                        tipo_pedido[i] <- tipo_pedido[i+1]
                    fimpara
                    tamanho <- tamanho - 1
                fimse
            fimse
        pare

        caso 7:
            escreva("Digite o ID do pedido: ") leia(idbusca)
            achou <- falso
            para i de 0 ate tamanho-1 faca
                se id_pedido[i] = idbusca entao
                    escreval("Pedido encontrado:")
                    escreval("[ID:", id_pedido[i], " | Cliente:", nome[i],
                             " | Item:", item_pedido[i], " | Qtde:", quantidade[i],
                             " | Valor:R$", valor_total[i]:0:2, " | Tipo:", tipo_pedido[i], "]")
                    achou <- verdadeiro
                fimse
            fimpara
            se nao achou entao
                escreval("Pedido não encontrado!")
            fimse
        pare

        caso 8:
            se tamanho = 0 entao
                escreval("Nenhum pedido na lista!")
            senao
                escreval("\nLista completa de pedidos:")
                para i de 0 ate tamanho-1 faca
                    escreval(i, " -> [ID:", id_pedido[i], " | Cliente:", nome[i],
                             " | Item:", item_pedido[i], " | Qtde:", quantidade[i],
                             " | Valor:R$", valor_total[i]:0:2, " | Tipo:", tipo_pedido[i], "]")
                fimpara
            fimse
        pare

        caso 0:
            escreval("Encerrando sistema...")
        pare

        caso contrario:
            escreval("Opção inválida!")
        pare
    ate opcao = 0
fimalgoritmo


funcao existeId(id : inteiro, tam : inteiro, listaId : vetor[20] de inteiro) : logico
var i : inteiro
inicio
    para i de 0 ate tam-1 faca
        se listaId[i] = id entao
            retorne verdadeiro
        fimse
    fimpara
    retorne falso
fimfuncao
