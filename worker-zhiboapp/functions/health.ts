import { handleFetch } from '../src/index'

export const onRequest = async (context: any) => handleFetch(context.request, context.env as any)
