<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@page contentType="text/html" pageEncoding="iso-8859-1"%>
<fmt:setLocale value="pt_BR"/>
<jsp:include page="/header.jsp"/>
<jsp:include page="/menu.jsp"/>

<div class="container-fluid">
    <h1 class="h3 mb-2 text-gray-800">Financeiro</h1>
    <p class="mb-4">Pagamentos Recebidos</p>

    <a class="btn btn-success mb-4" href="${pageContext.request.contextPath}/PagamentoNovo">
        <i class="fas fa-sticky-note"></i>
        <strong>Registrar Pagamento</strong>
    </a>

    <div class="card shadow">
        <div class="card-body">
            <table id="datatable" class="display">
                <thead>
                    <tr>
                        <th align="left">Id</th>
                        <th align="left">Data</th>
                        <th align="left">Cliente</th>
                        <th align="left">Modalidade / Plano</th>
                        <th align="left">Valor</th>
                        <th align="left">Forma de Pagamento</th>
                        <th align="center">Excluir</th>
                        <th align="center">Alterar</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="pagamento" items="${pagamentos}">
                        <tr>
                            <td align="left">${pagamento.id}</td>
                            <td align="left"><fmt:formatDate pattern="dd/MM/yyyy" value="${pagamento.dataPagamento}"/></td>
                            <td align="left">${pagamento.cliente.nomeCliente}</td>
                            <td align="left">${pagamento.plano.modalidade.nomeModalidade} - ${pagamento.plano.descricao}</td>
                            <td align="left">R$ <fmt:formatNumber value="${pagamento.valor}" minFractionDigits="2" maxFractionDigits="2"/></td>
                            <td align="left">
                                <c:choose>
                                    <c:when test="${pagamento.formaPagamento == 'DINHEIRO'}">Dinheiro</c:when>
                                    <c:when test="${pagamento.formaPagamento == 'PIX'}">PIX</c:when>
                                    <c:when test="${pagamento.formaPagamento == 'DEBITO'}">Débito</c:when>
                                    <c:when test="${pagamento.formaPagamento == 'CREDITO'}">Crédito</c:when>
                                    <c:otherwise>${pagamento.formaPagamento}</c:otherwise>
                                </c:choose>
                            </td>
                            <td align="center">
                                <a href="#" title="Excluir" onclick="deletar(${pagamento.id})">
                                    <button>Excluir</button>
                                </a>
                            </td>
                            <td align="center">
                                <a href="${pageContext.request.contextPath}/PagamentoCarregar?id=${pagamento.id}">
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
            "order": [],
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
            confirmButtonText: 'Sim, apague o pagamento!',
            cancelButtonText: 'Cancelar'
        }).then((result) => {
            if (result.isConfirmed) {
                $.ajax({
                    type: 'post',
                    url: '${pageContext.request.contextPath}/PagamentoExcluir',
                    data: { id: codigo },
                    success: function (data) {
                        if (data == 1) {
                            Swal.fire({
                                icon: 'success',
                                title: 'Sucesso',
                                text: 'Pagamento excluído com sucesso!',
                                showConfirmButton: false,
                                timer: 2000
                            }).then(function () {
                                window.location.href = "${pageContext.request.contextPath}/PagamentoListar";
                            });
                        } else {
                            Swal.fire({
                                icon: 'error',
                                title: 'Erro',
                                text: 'Não foi possível excluir o pagamento!',
                                showConfirmButton: false,
                                timer: 2000
                            });
                        }
                    },
                    error: function () {
                        window.location.href = "${pageContext.request.contextPath}/PagamentoListar";
                    }
                });
            }
        });
    }
</script>
<%@include file="/footer.jsp"%>
