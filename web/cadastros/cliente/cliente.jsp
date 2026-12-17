<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@page contentType="text/html" pageEncoding="iso-8859-1"%>
<jsp:include page="/header.jsp"/>
<jsp:include page="/menu.jsp"/>

<div class="container-fluid">
    <h1 class="h3 mb-2 text-gray-800">Clientes</h1>
    <p class="mb-4">Cadastro de Clientes</p>

    <a class="btn btn-success mb-4" href="${pageContext.request.contextPath}/ClienteNovo">
        <i class="fas fa-sticky-note"></i>
        <strong>Novo</strong>
    </a>

    <div class="card shadow">
        <div class="card-body">
            <table id="datatable" class="display">
                <thead>
                    <tr>
                        <th align="left">Id</th>
                        <th align="left">Nome</th>
                        <th align="left">Data de Nascimento</th>
                        <th align="left">CPF</th>
                        <th align="left">Telefone</th>
                        <th align="left">Planos</th>
                        <th align="center">Excluir</th>
                        <th align="center">Alterar</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="cliente" items="${clientes}">
                        <tr>
                            <td align="left">${cliente.id}</td>
                            <td align="left">${cliente.nomeCliente}</td>
                            <td align="left"><fmt:formatDate pattern="dd/MM/yyyy" value="${cliente.dataNasc}"/></td>
                            <td align="left">${cliente.cpf}</td>
                            <td align="left">${cliente.telefone}</td>
                            <td align="left">
                                <c:forEach var="plano" items="${cliente.planos}">
                                    ${plano.modalidade.nomeModalidade} - ${plano.descricao}<br>
                                </c:forEach>
                            </td>
                            <td align="center">
                                <a href="#" title="Excluir" onclick="deletar(${cliente.id})">
                                    <button>Excluir</button>
                                </a>
                            </td>
                            <td align="center">
                                <a href="${pageContext.request.contextPath}/ClienteCarregar?id=${cliente.id}">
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
            confirmButtonText: 'Sim, apague o cliente!',
            cancelButtonText: 'Cancelar'
        }).then((result) => {
            if (result.isConfirmed) {
                $.ajax({
                    type: 'post',
                    url: '${pageContext.request.contextPath}/ClienteExcluir',
                    data: { id: codigo },
                    success: function (data) {
                        if (data == 1) {
                            Swal.fire({
                                icon: 'success',
                                title: 'Sucesso',
                                text: 'Cliente excluído com sucesso!',
                                showConfirmButton: false,
                                timer: 2000
                            }).then(function () {
                                window.location.href = "${pageContext.request.contextPath}/ClienteListar";
                            });
                        } else {
                            Swal.fire({
                                icon: 'error',
                                title: 'Erro',
                                text: 'Não foi possível excluir o cliente! Verifique se há presenças ou pagamentos deste cliente.',
                                showConfirmButton: false,
                                timer: 3000
                            });
                        }
                    },
                    error: function () {
                        window.location.href = "${pageContext.request.contextPath}/ClienteListar";
                    }
                });
            }
        });
    }
</script>
<%@include file="/footer.jsp"%>
