import { useEffect, useState } from 'react'
import { api } from '../services/api'
import { Veiculo } from '../types/veiculo'

type Props = {
  onVeiculoSalvo: () => void
  veiculoParaEditar?: Veiculo | null
}

const FormularioVeiculo = ({ onVeiculoSalvo, veiculoParaEditar }: Props) => {
  const [form, setForm] = useState<Partial<Veiculo>>({
    veiculo: '',
    marca: '',
    ano: new Date().getFullYear(),
    descricao: '',
    vendido: false
  })

  useEffect(() => {
    if (veiculoParaEditar) {
      setForm(veiculoParaEditar)
    }
  }, [veiculoParaEditar])

  const handleChange = (e: React.ChangeEvent<HTMLInputElement | HTMLTextAreaElement>) => {
    const { name, value, type } = e.target
    const val = type === 'checkbox'
      ? (e.target as HTMLInputElement).checked
      : value
    setForm({ ...form, [name]: val })
  }

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault()
    try {
      if (form.id) {
        await api.put(`/${form.id}`, form)
      } else {
        await api.post('', form)
      }
      onVeiculoSalvo()
      setForm({
        veiculo: '',
        marca: '',
        ano: new Date().getFullYear(),
        descricao: '',
        vendido: false
      })
    } catch (err) {
      console.error('Erro ao salvar veículo:', err)
    }
  }

  return (
    <form onSubmit={handleSubmit} className="space-y-4 mb-6 p-4 bg-white rounded shadow">
      <h2 className="text-xl font-semibold mb-2">
        {form.id ? 'Editar veículo' : 'Cadastrar novo veículo'}
      </h2>

      <div>
        <input
          name="veiculo"
          placeholder="Veículo"
          value={form.veiculo}
          onChange={handleChange}
          required
          className="w-full border rounded px-3 py-2"
        />
      </div>

      <div>
        <input
          name="marca"
          placeholder="Marca"
          value={form.marca}
          onChange={handleChange}
          required
          className="w-full border rounded px-3 py-2"
        />
      </div>

      <div>
        <input
          name="ano"
          type="number"
          placeholder="Ano"
          value={form.ano}
          onChange={handleChange}
          required
          className="w-full border rounded px-3 py-2"
        />
      </div>

      <div>
        <textarea
          name="descricao"
          placeholder="Descrição"
          value={form.descricao}
          onChange={handleChange}
          className="w-full border rounded px-3 py-2 resize-none"
        />
      </div>

      <div className="flex items-center space-x-2">
        <input
          type="checkbox"
          name="vendido"
          checked={form.vendido}
          onChange={handleChange}
          className="h-4 w-4"
        />
        <label htmlFor="vendido" className="text-sm">Vendido</label>
      </div>

      <button
        type="submit"
        className="bg-blue-600 text-white px-4 py-2 rounded hover:bg-blue-700 transition-colors"
      >
        Salvar
      </button>
    </form>
  )
}

export default FormularioVeiculo
