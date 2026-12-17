<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@page contentType="text/html" pageEncoding="iso-8859-1"%>
<jsp:useBean id="hoje" class="java.util.Date"/>
<fmt:formatDate var="dataHoje" pattern="yyyy-MM-dd" value="${hoje}"/>
<jsp:include page="/header.jsp"/>
<jsp:include page="/menu.jsp"/>

<div class="container-fluid">
    <!-- Page Heading -->
    <h1 class="h3 mb-2 text-gray-800">Pagamento</h1>
    <p class="mb-4">Registro de Pagamento</p>

    <a id="btnVoltar" class="btn btn-secondary mb-4" href="${pageContext.request.contextPath}/PagamentoListar">
        <i class="fas fa-undo-alt"></i>
        <strong>Voltar</strong>
    </a>
    <div class="row">
        <!-- Campos de cadastramento -->
        <div class="col-lg-9">
            <div class="card shadow mb-4">
                <div class="card-body">
                    <div class="form-group">
                        <label>Id</label>
                        <input class="form-control" type="text" name="id" id="id"
                               value="${pagamento.id}" readonly="readonly"/>
                    </div>
                    <div class="form-group">
                        <label>Cliente</label>
                        <select class="form-control" name="idCliente" id="idCliente">
                            <option value="">Selecione</option>
                            <c:forEach var="cliente" items="${clientes}">
                                <option value="${cliente.id}" ${cliente.id == pagamento.cliente.id ? 'selected' : ''}>
                                    ${cliente.nomeCliente}
                                </option>
                            </c:forEach>
                        </select>
                    </div>
                    <div class="form-group">
                        <label>Modalidade / Plano</label>
                        <select class="form-control" name="idPlano" id="idPlano">
                            <option value="">Selecione o cliente primeiro</option>
                        </select>
                    </div>
                    <div class="form-group">
                        <label>Valor</label>
                        <input class="form-control" type="number" step="0.01" name="valor" id="valor"
                               value="${pagamento.valor}"/>
                    </div>
                    <div class="form-group">
                        <label>Data do Pagamento</label>
                        <input class="form-control" type="date" name="dataPagamento" id="dataPagamento" max="${dataHoje}"
                               value="<fmt:formatDate pattern="yyyy-MM-dd" value="${pagamento.dataPagamento}"/>"/>
                    </div>
                    <div class="form-group">
                        <label>Forma de Pagamento</label>
                        <select class="form-control" name="formaPagamento" id="formaPagamento">
                            <option value="">Selecione</option>
                            <option value="DINHEIRO" ${pagamento.formaPagamento == 'DINHEIRO' ? 'selected' : ''}>Dinheiro</option>
                            <option value="PIX" ${pagamento.formaPagamento == 'PIX' ? 'selected' : ''}>PIX</option>
                            <option value="DEBITO" ${pagamento.formaPagamento == 'DEBITO' ? 'selected' : ''}>Débito</option>
                            <option value="CREDITO" ${pagamento.formaPagamento == 'CREDITO' ? 'selected' : ''}>Crédito</option>
                        </select>
                    </div>
                    <!-- Botão de Confirmação -->
                    <div class="form-group">
                        <button class="btn btn-success" type="submit" id="submit" onclick="validarCampos()">
                            Salvar </button>
                    </div>
                </div>
            </div>
        </div>
    </div>
</div>

<script>
    var planosClientes = [
        <c:forEach var="cliente" items="${clientes}">
        <c:forEach var="plano" items="${cliente.planos}">
        {idCliente: '${cliente.id}', id: '${plano.id}', preco: ${plano.preco}, texto: '${plano.modalidade.nomeModalidade} - ${plano.descricao}'},
        </c:forEach>
        </c:forEach>
    ];

    $(document).ready(function () {
        carregarPlanosCliente($('#idCliente').val(), '${pagamento.plano.id}');

        $('#idCliente').change(function () {
            carregarPlanosCliente($(this).val(), '');
        });

        $('#idCliente').focus();
    });

    function carregarPlanosCliente(idCliente, idPlano) {
        var selPlano = $('#idPlano');
        selPlano.empty();
        if (idCliente === '') {
            selPlano.append('<option value="">Selecione o cliente primeiro</option>');
            return;
        }
        selPlano.append('<option value="">Selecione</option>');
        for (var i = 0; i < planosClientes.length; i++) {
            if (planosClientes[i].idCliente === idCliente) {
                selPlano.append('<option value="' + planosClientes[i].id + '">' + planosClientes[i].texto + '</option>');
            }
        }
        selPlano.val(idPlano);
    }

    function buscarPrecoPlano() {
        for (var i = 0; i < planosClientes.length; i++) {
            if (planosClientes[i].idCliente === $('#idCliente').val() && planosClientes[i].id === $('#idPlano').val()) {
                return planosClientes[i].preco;
            }
        }
        return 0;
    }

    function validarCampos() {
        if ($('#idCliente').val() === '') {
            Swal.fire({
                position: 'center',
                icon: 'error',
                title: 'Cliente não selecionado!',
                text: 'Selecione um cliente.',
                showConfirmButton: true,
                timer: 3000
            });
            $('#idCliente').focus();
        } else if ($('#idPlano').val() === '' || $('#idPlano').val() === null) {
            Swal.fire({
                position: 'center',
                icon: 'error',
                title: 'Plano não selecionado!',
                text: 'Selecione a modalidade / plano que está sendo pago.',
                showConfirmButton: true,
                timer: 3000
            });
            $('#idPlano').focus();
        } else if ($('#valor').val().trim() === '' || parseFloat($('#valor').val()) <= 0) {
            Swal.fire({
                position: 'center',
                icon: 'error',
                title: 'Valor inválido!',
                text: 'Informe um valor maior que zero.',
                showConfirmButton: true,
                timer: 3000
            });
            $('#valor').focus();
        } else if ($('#dataPagamento').val() === '') {
            Swal.fire({
                position: 'center',
                icon: 'error',
                title: 'Campo em branco!',
                text: 'Informe a data do pagamento.',
                showConfirmButton: true,
                timer: 3000
            });
            $('#dataPagamento').focus();
        } else if ($('#dataPagamento').val() > '${dataHoje}') {
            Swal.fire({
                position: 'center',
                icon: 'error',
                title: 'Data inválida!',
                text: 'A data do pagamento não pode ser maior que a data atual.',
                showConfirmButton: true,
                timer: 3000
            });
            $('#dataPagamento').focus();
        } else if ($('#formaPagamento').val() === '') {
            Swal.fire({
                position: 'center',
                icon: 'error',
                title: 'Forma de pagamento não selecionada!',
                text: 'Selecione a forma de pagamento.',
                showConfirmButton: true,
                timer: 3000
            });
            $('#formaPagamento').focus();
        } else {
            gravarDados();
        }
    }

    function gravarDados() {
        $.ajax({
            type: 'post',
            url: 'PagamentoCadastrar',
            data: {
                id: $('#id').val(),
                idCliente: $('#idCliente').val(),
                idPlano: $('#idPlano').val(),
                valor: $('#valor').val(),
                dataPagamento: $('#dataPagamento').val(),
                formaPagamento: $('#formaPagamento').val()
            },
            success: function (data) {
                if (data == 1) {
                    Swal.fire({
                        position: 'center',
                        icon: 'success',
                        title: 'Sucesso',
                        text: 'Pagamento registrado com sucesso!',
                        showConfirmButton: true,
                        timer: 3000
                    }).then(function () {
                        window.location.href = 'PagamentoListar';
                    });
                } else if (data == 3) {
                    Swal.fire({
                        position: 'center',
                        icon: 'error',
                        title: 'Data inválida!',
                        text: 'A data do pagamento não pode ser maior que a data atual.',
                        showConfirmButton: true,
                        timer: 5000
                    });
                } else if (data == 4) {
                    Swal.fire({
                        position: 'center',
                        icon: 'error',
                        title: 'Valor inválido!',
                        text: 'Informe um valor maior que zero.',
                        showConfirmButton: true,
                        timer: 5000
                    });
                } else if (data == 5) {
                    Swal.fire({
                        position: 'center',
                        icon: 'error',
                        title: 'Valor menor do que deveria!',
                        text: 'O valor do plano selecionado é R$ ' + buscarPrecoPlano().toFixed(2).replace('.', ',') + '. O pagamento não pode ser menor que isso.',
                        showConfirmButton: true,
                        timer: 5000
                    });
                } else {
                    Swal.fire({
                        position: 'center',
                        icon: 'error',
                        title: 'Não foi possível registrar o pagamento!',
                        showConfirmButton: true,
                        timer: 5000
                    });
                }
            },
            error: function () {
                Swal.fire({
                    position: 'center',
                    icon: 'error',
                    title: 'Erro de comunicação',
                    text: 'Falha na comunicação com o servidor.',
                    showConfirmButton: true,
                    timer: 5000
                });
            }
        });
    }
</script>
<jsp:include page="/footer.jsp"/>
