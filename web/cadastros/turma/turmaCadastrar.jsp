<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@page contentType="text/html" pageEncoding="iso-8859-1"%>
<jsp:include page="/header.jsp"/>
<jsp:include page="/menu.jsp"/>

<div class="container-fluid">
    <!-- Page Heading -->
    <h1 class="h3 mb-2 text-gray-800">Turma</h1>
    <p class="mb-4">Formulário de Turma</p>

    <a id="btnVoltar" class="btn btn-secondary mb-4" href="${pageContext.request.contextPath}/TurmaListar">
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
                               value="${turma.id}" readonly="readonly"/>
                    </div>
                    <div class="form-group">
                        <label>Modalidade</label>
                        <select class="form-control" name="idModalidade" id="idModalidade">
                            <option value="">Selecione</option>
                            <c:forEach var="modalidade" items="${modalidades}">
                                <option value="${modalidade.id}" ${modalidade.id == turma.modalidade.id ? 'selected' : ''}>
                                    ${modalidade.nomeModalidade}
                                </option>
                            </c:forEach>
                        </select>
                    </div>
                    <div class="form-group">
                        <label>Dia da Semana</label>
                        <select class="form-control" name="diaSemana" id="diaSemana">
                            <option value="">Selecione</option>
                            <option value="1" ${turma.diaSemana == 1 ? 'selected' : ''}>Domingo</option>
                            <option value="2" ${turma.diaSemana == 2 ? 'selected' : ''}>Segunda</option>
                            <option value="3" ${turma.diaSemana == 3 ? 'selected' : ''}>Terça</option>
                            <option value="4" ${turma.diaSemana == 4 ? 'selected' : ''}>Quarta</option>
                            <option value="5" ${turma.diaSemana == 5 ? 'selected' : ''}>Quinta</option>
                            <option value="6" ${turma.diaSemana == 6 ? 'selected' : ''}>Sexta</option>
                            <option value="7" ${turma.diaSemana == 7 ? 'selected' : ''}>Sábado</option>
                        </select>
                    </div>
                    <div class="form-group">
                        <label>Horário</label>
                        <input class="form-control" type="time" name="horario" id="horario"
                               value="<fmt:formatDate pattern="HH:mm" value="${turma.horario}"/>"/>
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
        } else if ($('#diaSemana').val() === '') {
            Swal.fire({
                position: 'center',
                icon: 'error',
                title: 'Dia não selecionado!',
                text: 'Selecione o dia da semana.',
                showConfirmButton: true,
                timer: 3000
            });
            $('#diaSemana').focus();
        } else if ($('#horario').val() === '') {
            Swal.fire({
                position: 'center',
                icon: 'error',
                title: 'Campo em branco!',
                text: 'Informe o horário da turma.',
                showConfirmButton: true,
                timer: 3000
            });
            $('#horario').focus();
        } else {
            gravarDados();
        }
    }

    function gravarDados() {
        $.ajax({
            type: 'post',
            url: 'TurmaCadastrar',
            data: {
                id: $('#id').val(),
                idModalidade: $('#idModalidade').val(),
                diaSemana: $('#diaSemana').val(),
                horario: $('#horario').val()
            },
            success: function (data) {
                if (data == 1) {
                    Swal.fire({
                        position: 'center',
                        icon: 'success',
                        title: 'Sucesso',
                        text: 'Turma gravada com sucesso!',
                        showConfirmButton: true,
                        timer: 3000
                    }).then(function () {
                        window.location.href = 'TurmaListar';
                    });
                } else {
                    Swal.fire({
                        position: 'center',
                        icon: 'error',
                        title: 'Não foi possível gravar a turma!',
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
