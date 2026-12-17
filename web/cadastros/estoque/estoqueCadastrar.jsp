<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@page contentType="text/html" pageEncoding="iso-8859-1"%>
<jsp:include page="/header.jsp"/>
<jsp:include page="/menu.jsp"/>

<div class="container-fluid">
    <!-- Page Heading -->
    <h1 class="h3 mb-2 text-gray-800">Estoque</h1>
    <p class="mb-4">Formulário de Produto</p>

    <a id="btnVoltar" class="btn btn-secondary mb-4" href="${pageContext.request.contextPath}/EstoqueListar">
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
                               value="${estoque.id}" readonly="readonly"/>
                    </div>
                    <div class="form-group">
                        <label>Nome do Produto</label>
                        <input class="form-control" type="text" name="nomeItem" id="nomeItem"
                               value="${estoque.nomeItem}" size="100" maxlength="100"/>
                    </div>
                    <div class="form-group">
                        <label>Descrição</label>
                        <input class="form-control" type="text" name="descricao" id="descricao"
                               value="${estoque.descricao}"/>
                    </div>
                    <div class="form-group">
                        <label>Quantidade</label>
                        <input class="form-control" type="number" name="quantidade" id="quantidade"
                               value="${estoque.quantidade}"/>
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
        $('#nomeItem').focus();
    });

    function validarCampos() {
        if ($('#nomeItem').val().trim() === '') {
            Swal.fire({
                position: 'center',
                icon: 'error',
                title: 'Campo em branco!',
                text: 'O nome do produto não pode estar vazio.',
                showConfirmButton: true,
                timer: 3000
            });
            $('#nomeItem').focus();
        } else if ($('#quantidade').val().trim() === '' || parseInt($('#quantidade').val()) < 0) {
            Swal.fire({
                position: 'center',
                icon: 'error',
                title: 'Quantidade inválida!',
                text: 'Informe uma quantidade maior ou igual a zero.',
                showConfirmButton: true,
                timer: 3000
            });
            $('#quantidade').focus();
        } else {
            gravarDados();
        }
    }

    function gravarDados() {
        $.ajax({
            type: 'post',
            url: 'EstoqueCadastrar',
            data: {
                id: $('#id').val(),
                nomeItem: $('#nomeItem').val().trim(),
                descricao: $('#descricao').val().trim(),
                quantidade: $('#quantidade').val()
            },
            success: function (data) {
                if (data == 1) {
                    Swal.fire({
                        position: 'center',
                        icon: 'success',
                        title: 'Sucesso',
                        text: 'Produto gravado com sucesso!',
                        showConfirmButton: true,
                        timer: 3000
                    }).then(function () {
                        window.location.href = 'EstoqueListar';
                    });
                } else {
                    Swal.fire({
                        position: 'center',
                        icon: 'error',
                        title: 'Não foi possível gravar o produto!',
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
