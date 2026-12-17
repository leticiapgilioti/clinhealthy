<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@page contentType="text/html" pageEncoding="iso-8859-1"%>
<fmt:setLocale value="pt_BR"/>
<jsp:include page="/header.jsp"/>
<jsp:include page="/menu.jsp"/>

<div class="container-fluid">
    <h1 class="h3 mb-2 text-gray-800">Planos</h1>
    <p class="mb-4">Cadastro de Planos</p>

    <a class="btn btn-success mb-4" href="${pageContext.request.contextPath}/PlanoNovo">
        <i class="fas fa-sticky-note"></i>
        <strong>Novo</strong>
    </a>

    <div class="card shadow">
        <div class="card-body">
            <table id="datatable" class="display">
                <thead>
                    <tr>
                        <th align="left">Id</th>
                        <th align="left">Modalidade</th>
                        <th align="left">Descrição</th>
                        <th align="left">Vezes na Semana</th>
                        <th align="left">Preço</th>
                        <th align="center">Excluir</th>
                        <th align="center">Alterar</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="plano" items="${planos}">
                        <tr>
                            <td align="left">${plano.id}</td>
                            <td align="left">${plano.modalidade.nomeModalidade}</td>
                            <td align="left">${plano.descricao}</td>
                            <td align="left">${plano.vezesSemana}</td>
                            <td align="left">R$ <fmt:formatNumber value="${plano.preco}" minFractionDigits="2" maxFractionDigits="2"/></td>
                            <td align="center">
                                <a href="#" title="Excluir" onclick="deletar(${plano.id})">
                                    <button>Excluir</button>
                                </a>
                            </td>
                            <td align="center">
                                <a href="${pageContext.request.contextPath}/PlanoCarregar?id=${plano.id}">
                                    <button>Alterar</button>
                                </a>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
    </div>
</div>

<script>
    $(document).ready(function () {
        $('#datatable').DataTable({
            "oLanguage": {
                "sLengthMenu": "Mostrar _MENU_ registros",
                "sZeroRecords": "Nenhum registro encontrado.",
                "sInfo": "Mostrando de _START_ até _END_ de _TOTAL_ registros",
                "sInfoEmpty": "Mostrando de 0 até 0 de 0 registros",
                "sInfoFiltered": "",
                "sSearch": "Buscar:",
                "oPaginate": {
                    "sFirst": "Primeiro",
                    "sPrevious": "Anterior",
                    "sNext": "Seguinte",
                    "sLast": "Último"
                }
            }
        });
    });

    function deletar(codigo) {
        Swal.fire({
            title: 'Você tem certeza?',
            text: "Você não poderá recuperar depois!",
            icon: 'warning',
            showCancelButton: true,
            confirmButtonColor: '#3085d6',
            cancelButtonColor: '#d33',
            confirmButtonText: 'Sim, apague o plano!',
            cancelButtonText: 'Cancelar'
        }).then((result) => {
            if (result.isConfirmed) {
                $.ajax({
                    type: 'post',
                    url: '${pageContext.request.contextPath}/PlanoExcluir',
                    data: { id: codigo },
                    success: function (data) {
                        if (data == 1) {
                            Swal.fire({
                                icon: 'success',
                                title: 'Sucesso',
                                text: 'Plano excluído com sucesso!',
                                showConfirmButton: false,
                                timer: 2000
                            }).then(function () {
                                window.location.href = "${pageContext.request.contextPath}/PlanoListar";
                            });
                        } else {
                            Swal.fire({
                                icon: 'error',
                                title: 'Erro',
                                text: 'Não foi possível excluir o plano! Verifique se há clientes com este plano.',
                                showConfirmButton: false,
                                timer: 3000
                            });
                        }
                    },
                    error: function () {
                        window.location.href = "${pageContext.request.contextPath}/PlanoListar";
                    }
                });
            }
        });
    }
</script>
<%@include file="/footer.jsp"%>
