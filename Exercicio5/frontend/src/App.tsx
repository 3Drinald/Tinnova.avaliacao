import { useEffect, useState } from 'react'
import { api } from './services/api'
import { Veiculo } from './types/veiculo'
import FormularioVeiculo from './components/FormularioVeiculo'
import DashboardResumo from './components/DashboardResumo'

function App() {
  const [veiculos, setVeiculos] = useState<Veiculo[]>([])
  const [veiculoEditando, setVeiculoEditando] = useState<Veiculo | null>(null)
  const [refreshSignal, setRefreshSignal] = useState(0)

  const carregarVeiculos = () => {
    api.get<Veiculo[]>('')
      .then((response) => setVeiculos(response.data))
      .catch((error) => console.error('Erro ao carregar veículos:', error))
  }

  const atualizarTudo = () => {
    carregarVeiculos()
    setRefreshSignal(prev => prev + 1)
  }

  const excluirVeiculo = async (id: number | undefined) => {
    if (!id) return
    const confirmar = window.confirm('Tem certeza que deseja excluir este veículo?')
    if (!confirmar) return
    try {
      await api.delete(`/${id}`)
      atualizarTudo()
    } catch (err) {
      console.error('Erro ao excluir veículo:', err)
    }
  }

  const editarVeiculo = (veiculo: Veiculo) => {
    setVeiculoEditando(veiculo)
    window.scrollTo({ top: 0, behavior: 'smooth' })
  }

  const popularBanco = async () => {
    try {
      const response = await api.post('/popular')
      alert(response.data)
      atualizarTudo()
    } catch (error) {
      console.error('Erro ao popular o banco:', error)
      alert('Erro ao popular o banco.')
    }
  }

  useEffect(() => {
    carregarVeiculos()
  }, [])

  return (
    <div className="min-h-screen bg-gray-50 py-10">
      <div className="max-w-7xl mx-auto px-6">
        <h1 className="text-4xl font-bold text-blue-600 mb-6">Gerenciador de Veículos</h1>

        <div className="mb-6">
          <button
            onClick={popularBanco}
            className="px-6 py-2 bg-blue-500 hover:bg-blue-600 text-white font-semibold rounded shadow"
          >
            Popular Banco
          </button>
        </div>

        <FormularioVeiculo
          onVeiculoSalvo={atualizarTudo}
          veiculoParaEditar={veiculoEditando}
        />

        <div className="grid md:grid-cols-2 gap-10 mt-10">
          <div>
            <h2 className="text-2xl font-semibold text-gray-700 mb-4">Lista de Veículos</h2>
            <ul className="space-y-4">
              {veiculos.map((v) => (
                <li key={v.id} className="border rounded-lg p-4 bg-white shadow">
                  <p className="font-bold text-lg text-gray-800">{v.veiculo}</p>
                  <p className="text-gray-600">{v.marca} ({v.ano})</p>
                  <p className="text-sm text-gray-500">{v.descricao}</p>
                  <p className="mt-1 text-sm">Vendido: <span className="font-medium">{v.vendido ? 'Sim' : 'Não'}</span></p>
                  <div className="mt-3 space-x-2">
                    <button
                      onClick={() => editarVeiculo(v)}
                      className="px-3 py-1 bg-yellow-400 hover:bg-yellow-500 text-white rounded"
                    >
                      Editar
                    </button>
                    <button
                      onClick={() => excluirVeiculo(v.id)}
                      className="px-3 py-1 bg-red-500 hover:bg-red-600 text-white rounded"
                    >
                      Excluir
                    </button>
                  </div>
                </li>
              ))}
            </ul>
          </div>

          <div>
            <DashboardResumo refreshSignal={refreshSignal} />
          </div>
        </div>
      </div>
    </div>
  )
}

export default App
