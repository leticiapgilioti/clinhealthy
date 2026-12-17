<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@page contentType="text/html" pageEncoding="iso-8859-1"%>
<jsp:include page="/header.jsp"/>
<jsp:include page="/menu.jsp"/>

<div class="container-fluid">
    <!-- Page Heading -->
    <h1 class="h3 mb-2 text-gray-800">Presença</h1>
    <p class="mb-4">Formulário de Presença</p>

    <a id="btnVoltar" class="btn btn-secondary mb-4" href="${pageContext.request.contextPath}/PresencaListar">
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
                               value="${presenca.id}" readonly="readonly"/>
                    </div>
                    <div class="form-group">
                        <label>Data</label>
                        <input class="form-control" type="date" name="dataPresenca" id="dataPresenca"
                               value="<fmt:formatDate pattern="yyyy-MM-dd" value="${presenca.dataPresenca}"/>"/>
                    </div>
                    <div class="form-group">
                        <label>Cliente</label>
                        <select class="form-control" name="idCliente" id="idCliente">
                            <option value="">Selecione</option>
                            <c:forEach var="cliente" items="${clientes}">
                                <option value="${cliente.id}" ${cliente.id == presenca.cliente.id ? 'selected' : ''}>
                                    ${cliente.nomeCliente}
                                </option>
                            </c:forEach>
                        </select>
                    </div>
                    <div class="form-group">
                        <label>Turma</label>
                        <select class="form-control" name="idTurma" id="idTurma">
                            <option value="">Selecione</option>
                            <c:forEach var="turma" items="${turmas}">
                                <option value="${turma.id}" ${turma.id == presenca.turma.id ? 'selected' : ''}>
                                    ${turma.modalidade.nomeModalidade} - ${turma.nomeDiaSemana}
                                    <fmt:formatDate pattern="HH:mm" value="${turma.horario}"/>
                                </option>
                            </c:forEach>
                        </select>
                    </div>
                    <div class="form-group">
                        <div class="form-check">
                            <input class="form-check-input" type="checkbox" name="presente" id="presente"
                                   ${presenca.presente ? 'checked' : ''}/>
                            <label class="form-check-label" for="presente">Presente</label>
                        </div>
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
        $('#idCliente').focus();
    });

    function validarCampos() {
        if ($('#dataPresenca').val() === '') {
            Swal.fire({
                position: 'center',
                icon: 'error',
                title: 'Campo em branco!',
                text: 'Informe a data.',
                showConfirmButton: true,
                timer: 3000
            });
            $('#dataPresenca').focus();
        } else if ($('#idCliente').val() === '') {
            Swal.fire({
                position: 'center',
                icon: 'error',
                title: 'Cliente não selecionado!',
                text: 'Selecione um cliente.',
                showConfirmButton: true,
                timer: 3000
            });
            $('#idCliente').focus();
        } else if ($('#idTurma').val() === '') {
            Swal.fire({
                position: 'center',
                icon: 'error',
                title: 'Turma não selecionada!',
                text: 'Selecione uma turma.',
                showConfirmButton: true,
                timer: 3000
            });
            $('#idTurma').focus();
        } else {
            gravarDados();
        }
    }

    function gravarDados() {
        $.ajax({
            type: 'post',
            url: 'PresencaCadastrar',
            data: {
                id: $('#id').val(),
                dataPresenca: $('#dataPresenca').val(),
                idCliente: $('#idCliente').val(),
                idTurma: $('#idTurma').val(),
                presente: $('#presente').is(':checked')
            },
            success: function (data) {
                if (data == 1) {
                    Swal.fire({
                        position: 'center',
                        icon: 'success',
                        title: 'Sucesso',
                        text: 'Presença gravada com sucesso!',
                        showConfirmButton: true,
                        timer: 3000
                    }).then(function () {
                        window.location.href = 'PresencaListar';
                    });
                } else {
                    Swal.fire({
                        position: 'center',
                        icon: 'error',
                        title: 'Não foi possível gravar a presença!',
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
