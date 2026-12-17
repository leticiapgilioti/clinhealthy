<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@page contentType="text/html" pageEncoding="iso-8859-1"%>
<jsp:include page="/header.jsp"/>
<jsp:include page="/menu.jsp"/>

<div class="container-fluid">
    <!-- Page Heading -->
    <h1 class="h3 mb-2 text-gray-800">Plano</h1>
    <p class="mb-4">Formulário de Plano</p>

    <a id="btnVoltar" class="btn btn-secondary mb-4" href="${pageContext.request.contextPath}/PlanoListar">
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
                               value="${plano.id}" readonly="readonly"/>
                    </div>
                    <div class="form-group">
                        <label>Modalidade</label>
                        <select class="form-control" name="idModalidade" id="idModalidade">
                            <option value="">Selecione</option>
                            <c:forEach var="modalidade" items="${modalidades}">
                                <option value="${modalidade.id}" ${modalidade.id == plano.modalidade.id ? 'selected' : ''}>
                                    ${modalidade.nomeModalidade}
                                </option>
                            </c:forEach>
                        </select>
                    </div>
                    <div class="form-group">
                        <label>Descrição</label>
                        <input class="form-control" type="text" name="descricao" id="descricao"
                               value="${plano.descricao}" maxlength="100"/>
                    </div>
                    <div class="form-group">
                        <label>Vezes na Semana</label>
                        <input class="form-control" type="number" name="vezesSemana" id="vezesSemana"
                               value="${plano.vezesSemana}"/>
                    </div>
                    <div class="form-group">
                        <label>Preço</label>
                        <input class="form-control" type="number" step="0.01" name="preco" id="preco"
                               value="${plano.preco}"/>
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
    $(document).ready(function () {
        $('#idModalidade').focus();
    });

    function validarCampos() {
        if ($('#idModalidade').val() === '') {
            Swal.fire({
                position: 'center',
                icon: 'error',
                title: 'Modalidade não selecionada!',
                text: 'Selecione uma modalidade.',
                showConfirmButton: true,
                timer: 3000
            });
            $('#idModalidade').focus();
        } else if ($('#descricao').val().trim() === '') {
            Swal.fire({
                position: 'center',
                icon: 'error',
                title: 'Campo em branco!',
                text: 'A descrição do plano não pode estar vazia.',
                showConfirmButton: true,
                timer: 3000
            });
            $('#descricao').focus();
        } else if ($('#vezesSemana').val().trim() !== '' && parseInt($('#vezesSemana').val()) <= 0) {
            Swal.fire({
                position: 'center',
                icon: 'error',
                title: 'Vezes na semana inválida!',
                text: 'Informe um número maior que zero ou deixe em branco.',
                showConfirmButton: true,
                timer: 3000
            });
            $('#vezesSemana').focus();
        } else if ($('#preco').val().trim() === '' || parseFloat($('#preco').val()) <= 0) {
            Swal.fire({
                position: 'center',
                icon: 'error',
                title: 'Preço inválido!',
                text: 'Informe um preço maior que zero.',
                showConfirmButton: true,
                timer: 3000
            });
            $('#preco').focus();
        } else {
            gravarDados();
        }
    }

    function gravarDados() {
        $.ajax({
            type: 'post',
            url: 'PlanoCadastrar',
            data: {
                id: $('#id').val(),
                idModalidade: $('#idModalidade').val(),
                descricao: $('#descricao').val().trim(),
                vezesSemana: $('#vezesSemana').val(),
                preco: $('#preco').val()
            },
            success: function (data) {
                if (data == 1) {
                    Swal.fire({
                        position: 'center',
                        icon: 'success',
                        title: 'Sucesso',
                        text: 'Plano gravado com sucesso!',
                        showConfirmButton: true,
                        timer: 3000
                    }).then(function () {
                        window.location.href = 'PlanoListar';
                    });
                } else {
                    Swal.fire({
                        position: 'center',
                        icon: 'error',
                        title: 'Não foi possível gravar o plano!',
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
