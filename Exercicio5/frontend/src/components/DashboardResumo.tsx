import { useEffect, useState } from 'react'
import { api } from '../services/api'
import { Veiculo } from '../types/veiculo'

type Props = {
  refreshSignal: number // número que muda e dispara atualização
}

const DashboardResumo = ({ refreshSignal }: Props) => {
  const [naoVendidos, setNaoVendidos] = useState<Veiculo[]>([])
  const [porMarca, setPorMarca] = useState<{ [marca: string]: number }>({})
  const [porDecada, setPorDecada] = useState<{ [decada: string]: number }>({})
  const [ultimaSemana, setUltimaSemana] = useState<Veiculo[]>([])

  useEffect(() => {
    api.get<Veiculo[]>('/nao-vendidos').then(res => setNaoVendidos(res.data))
    api.get<{ [marca: string]: number }>('/por-marca').then(res => setPorMarca(res.data))
    api.get<{ [decada: string]: number }>('/por-decada').then(res => setPorDecada(res.data))
    api.get<Veiculo[]>('/ultima-semana').then(res => setUltimaSemana(res.data))
  }, [refreshSignal]) // atualiza sempre que o número mudar

  return (
    <div className="mt-10 p-6 border rounded-lg shadow bg-white">
      <h2 className="text-2xl font-semibold mb-4 text-gray-700">Resumo</h2>

      <div className="mb-2">
        <span className="font-medium text-gray-800">Veículos não vendidos:</span>{' '}
        {naoVendidos.length}
      </div>

      <div className="mb-4">
        <span className="font-medium text-gray-800">Veículos cadastrados na última semana:</span>{' '}
        {ultimaSemana.length}
      </div>

      <div className="mb-4">
        <h3 className="font-semibold text-gray-700 mb-1">Distribuição por marca:</h3>
        <ul className="list-disc list-inside text-gray-600">
          {Object.entries(porMarca).map(([marca, total]) => (
            <li key={marca}>{marca}: {total}</li>
          ))}
        </ul>
      </div>

      <div>
        <h3 className="font-semibold text-gray-700 mb-1">Distribuição por década:</h3>
        <ul className="list-disc list-inside text-gray-600">
          {Object.entries(porDecada).map(([decada, total]) => (
            <li key={decada}>{decada}: {total}</li>
          ))}
        </ul>
      </div>
    </div>
  )
}

export default DashboardResumo
