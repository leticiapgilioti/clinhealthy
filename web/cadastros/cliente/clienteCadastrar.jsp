<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@page contentType="text/html" pageEncoding="iso-8859-1"%>
<jsp:useBean id="hoje" class="java.util.Date"/>
<fmt:formatDate var="dataHoje" pattern="yyyy-MM-dd" value="${hoje}"/>
<jsp:include page="/header.jsp"/>
<jsp:include page="/menu.jsp"/>

<div class="container-fluid">
    <!-- Page Heading -->
    <h1 class="h3 mb-2 text-gray-800">Cliente</h1>
    <p class="mb-4">Formulário de Cliente</p>

    <a id="btnVoltar" class="btn btn-secondary mb-4" href="${pageContext.request.contextPath}/ClienteListar">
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
                               value="${cliente.id}" readonly="readonly"/>
                    </div>
                    <div class="form-group">
                        <label>Nome</label>
                        <input class="form-control" type="text" name="nomeCliente" id="nomeCliente"
                               value="${cliente.nomeCliente}" size="100" maxlength="200"/>
                    </div>
                    <div class="form-group">
                        <label>Data de Nascimento</label>
                        <input class="form-control" type="date" name="dataNasc" id="dataNasc" max="${dataHoje}"
                               value="<fmt:formatDate pattern="yyyy-MM-dd" value="${cliente.dataNasc}"/>"/>
                    </div>
                    <div class="form-group">
                        <label>CPF</label>
                        <input class="form-control" type="text" name="cpf" id="cpf"
                               value="${cliente.cpf}" maxlength="11"/>
                    </div>
                    <div class="form-group">
                        <label>Telefone</label>
                        <input class="form-control" type="text" name="telefone" id="telefone"
                               value="${cliente.telefone}" maxlength="20"/>
                    </div>
                    <div class="form-group">
                        <label>Modalidades e Planos</label>
                        <div id="listaPlanos"></div>
                        <button class="btn btn-success btn-sm" type="button" onclick="adicionarPlano('', '')">
                            Adicionar</button>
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

<div id="modeloPlano" style="display: none;">
    <div class="form-row mb-2 linhaPlano">
        <div class="col-md-5">
            <select class="form-control selModalidade">
                <option value="">Selecione a modalidade</option>
                <c:forEach var="modalidade" items="${modalidades}">
                    <option value="${modalidade.id}">${modalidade.nomeModalidade}</option>
                </c:forEach>
            </select>
        </div>
        <div class="col-md-5">
            <select class="form-control selPlano">
                <option value="">Selecione o plano</option>
            </select>
        </div>
        <div class="col-md-2">
            <button class="btn btn-danger btnRemover" type="button">Remover</button>
        </div>
    </div>
</div>

<script>
    var planosDisponiveis = [
        <c:forEach var="plano" items="${planos}">
        {id: '${plano.id}', idModalidade: '${plano.modalidade.id}', texto: '${plano.descricao} (R$ <fmt:formatNumber value="${plano.preco}" minFractionDigits="2" maxFractionDigits="2"/>)'},
        </c:forEach>
    ];

    $(document).ready(function () {
        <c:forEach var="planoCliente" items="${cliente.planos}">
        adicionarPlano('${planoCliente.modalidade.id}', '${planoCliente.id}');
        </c:forEach>

        if ($('#listaPlanos .linhaPlano').length === 0) {
            adicionarPlano('', '');
        }

        $('#listaPlanos').on('change', '.selModalidade', function () {
            carregarPlanos($(this).closest('.linhaPlano'), $(this).val(), '');
        });

        $('#listaPlanos').on('click', '.btnRemover', function () {
            $(this).closest('.linhaPlano').remove();
        });

        $('#cpf').blur(function (e) {
            if (e.relatedTarget && (e.relatedTarget.id === 'btnVoltar' || e.relatedTarget.id === 'submit')) {
                return;
            }

            var cpfLimpo = $('#cpf').val().replace(/\D/g, '');
            if (cpfLimpo === '') {
                return;
            }

            if (!validarCPF(cpfLimpo)) {
                Swal.fire({
                    position: 'center',
                    icon: 'error',
                    title: 'Verifique o CPF!',
                    text: 'O CPF informado não é válido.',
                    showConfirmButton: true,
                    timer: 4000
                });
            } else {
                $.ajax({
                    type: 'get',
                    url: 'ClienteVerificarCpf',
                    data: {cpf: cpfLimpo, id: $('#id').val()},
                    success: function (response) {
                        if (response == '1') {
                            Swal.fire({
                                position: 'center',
                                icon: 'warning',
                                title: 'CPF já cadastrado!',
                                text: 'Por favor, verifique o CPF informado.',
                                showConfirmButton: true,
                                timer: 4000
                            });
                        }
                    },
                    error: function () {
                        console.log("Erro ao verificar CPF no servidor.");
                    }
                });
            }
        });

        $('#nomeCliente').focus();
    });

    function adicionarPlano(idModalidade, idPlano) {
        var linha = $('#modeloPlano .linhaPlano').clone();
        $('#listaPlanos').append(linha);
        linha.find('.selModalidade').val(idModalidade);
        carregarPlanos(linha, idModalidade, idPlano);
    }

    function carregarPlanos(linha, idModalidade, idPlano) {
        var selPlano = linha.find('.selPlano');
        selPlano.empty();
        selPlano.append('<option value="">Selecione o plano</option>');
        for (var i = 0; i < planosDisponiveis.length; i++) {
            if (planosDisponiveis[i].idModalidade === idModalidade) {
                selPlano.append('<option value="' + planosDisponiveis[i].id + '">' + planosDisponiveis[i].texto + '</option>');
            }
        }
        selPlano.val(idPlano);
    }

    function modalidadeRepetida() {
        var modalidades = [];
        var repetida = false;
        $('#listaPlanos .selModalidade').each(function () {
            if (modalidades.indexOf($(this).val()) >= 0) {
                repetida = true;
            }
            modalidades.push($(this).val());
        });
        return repetida;
    }

    function validarCampos() {
        var cpf = $('#cpf').val().replace(/\D/g, '');

        if ($('#nomeCliente').val().trim() === '') {
            Swal.fire({
                position: 'center',
                icon: 'error',
                title: 'Campo em branco!',
                text: 'O nome do cliente não pode estar vazio.',
                showConfirmButton: true,
                timer: 3000
            });
            $('#nomeCliente').focus();
        } else if ($('#dataNasc').val() === '') {
            Swal.fire({
                position: 'center',
                icon: 'error',
                title: 'Campo em branco!',
                text: 'Informe a data de nascimento.',
                showConfirmButton: true,
                timer: 3000
            });
            $('#dataNasc').focus();
        } else if ($('#dataNasc').val() > '${dataHoje}') {
            Swal.fire({
                position: 'center',
                icon: 'error',
                title: 'Data inválida!',
                text: 'A data de nascimento não pode ser maior que a data atual.',
                showConfirmButton: true,
                timer: 3000
            });
            $('#dataNasc').focus();
        } else if (!validarCPF(cpf)) {
            Swal.fire({
                position: 'center',
                icon: 'error',
                title: 'CPF inválido!',
                text: 'O CPF informado não é válido.',
                showConfirmButton: true,
                timer: 3000
            });
            $('#cpf').focus();
        } else if ($('#telefone').val().trim() === '') {
            Swal.fire({
                position: 'center',
                icon: 'error',
                title: 'Campo em branco!',
                text: 'O telefone não pode estar vazio.',
                showConfirmButton: true,
                timer: 3000
            });
            $('#telefone').focus();
        } else if ($('#listaPlanos .linhaPlano').length === 0) {
            Swal.fire({
                position: 'center',
                icon: 'error',
                title: 'Nenhum plano adicionado!',
                text: 'Adicione pelo menos uma modalidade com o plano.',
                showConfirmButton: true,
                timer: 3000
            });
        } else if ($('#listaPlanos .selPlano').filter(function () { return $(this).val() === '' || $(this).val() === null; }).length > 0) {
            Swal.fire({
                position: 'center',
                icon: 'error',
                title: 'Plano não selecionado!',
                text: 'Escolha a modalidade e o plano em todas as linhas, ou remova a linha.',
                showConfirmButton: true,
                timer: 3000
            });
        } else if (modalidadeRepetida()) {
            Swal.fire({
                position: 'center',
                icon: 'error',
                title: 'Modalidade repetida!',
                text: 'Cada modalidade só pode ser adicionada uma vez.',
                showConfirmButton: true,
                timer: 3000
            });
        } else {
            gravarDados();
        }
    }

    function gravarDados() {
        var planos = [];
        $('#listaPlanos .selPlano').each(function () {
            planos.push($(this).val());
        });

        $.ajax({
            type: 'post',
            url: 'ClienteCadastrar',
            traditional: true,
            data: {
                id: $('#id').val(),
                nomeCliente: $('#nomeCliente').val().trim(),
                dataNasc: $('#dataNasc').val(),
                cpf: $('#cpf').val(),
                telefone: $('#telefone').val().trim(),
                planos: planos
            },
            success: function (data) {
                if (data == 1) {
                    Swal.fire({
                        position: 'center',
                        icon: 'success',
                        title: 'Sucesso',
                        text: 'Cliente gravado com sucesso!',
                        showConfirmButton: true,
                        timer: 3000
                    }).then(function () {
                        window.location.href = 'ClienteListar';
                    });
                } else if (data == 2) {
                    Swal.fire({
                        position: 'center',
                        icon: 'warning',
                        title: 'CPF já cadastrado!',
                        text: 'Já existe um cliente com este CPF.',
                        showConfirmButton: true,
                        timer: 5000
                    });
                } else if (data == 3) {
                    Swal.fire({
                        position: 'center',
                        icon: 'error',
                        title: 'Data inválida!',
                        text: 'A data de nascimento não pode ser maior que a data atual.',
                        showConfirmButton: true,
                        timer: 5000
                    });
                } else if (data == 4) {
                    Swal.fire({
                        position: 'center',
                        icon: 'error',
                        title: 'CPF inválido!',
                        text: 'O CPF informado não é válido.',
                        showConfirmButton: true,
                        timer: 5000
                    });
                } else {
                    Swal.fire({
                        position: 'center',
                        icon: 'error',
                        title: 'Não foi possível gravar o cliente!',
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
